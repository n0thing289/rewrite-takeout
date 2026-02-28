package com.sky.controller.admin;

import com.sky.domain.dto.report.DataOverViewQueryDTO;
import com.sky.domain.vo.report.OrdersStatisticsVO;
import com.sky.domain.vo.report.Top10StatisticVO;
import com.sky.domain.vo.report.TurnoverStatisticVO;
import com.sky.domain.vo.report.UserStatisticVO;
import com.sky.result.Result;
import com.sky.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Tag(name = "数据统计相关接口")
@RestController
@RequestMapping("/admin/report")
@Slf4j
public class ReportController {

    @Resource
    private ReportService reportServiceImpl;



    /**
     * 查询销量排名top10接口
     * TODO 写user订单的控制器接口接口时要注意下这里，销量是需要单品销量和套餐销量的，这里是只按照order_detail表的name字段来做的
     *
     * @param dto
     * @return
     */
    @Operation(summary = "查询销量排名top10接口")
    @GetMapping("/top10")
    public Result<Top10StatisticVO> top10(DataOverViewQueryDTO dto) {
        log.info("查询销量排名top10: {}", dto);
        Top10StatisticVO vo = reportServiceImpl.top10(dto);
        return Result.success(vo);
    }

    /**
     * 用户统计接口
     *
     * @param dto
     * @return
     */
    @Operation(description = "用户统计接口")
    @GetMapping("/userStatistics")
    public Result<UserStatisticVO> userStatistics(DataOverViewQueryDTO dto) {
        log.info("用户统计接口: {}", dto);
        UserStatisticVO vo = reportServiceImpl.userStatistics(dto);
        return Result.success(null, vo);
    }

    /**
     * 营业额统计接口
     *
     * @param dto
     * @return
     */
    @Operation(description = "营业额统计接口")
    @GetMapping("/turnoverStatistics")
    public Result<?> turnoverStatistics(DataOverViewQueryDTO dto) {
        log.info("营业额统计接口: {}", dto);
        TurnoverStatisticVO vo = reportServiceImpl.turnoverStatistics(dto);
        return Result.success(vo);
    }

    /**
     * 订单统计接口
     * @param dto
     * @return
     */
    @Operation(description = "订单统计接口")
    @GetMapping("/ordersStatistics")
    public Result<?> ordersStatistics(DataOverViewQueryDTO dto){
        log.info("订单统计接口: {}", dto);
        OrdersStatisticsVO vo = reportServiceImpl.ordersStatistics(dto);
        return Result.success(vo);
    }

    /**
     * 导出Excel报表接口
     * @return
     */
    @Operation(description = "导出Excel报表接口")
    @GetMapping("/export")
    public void export(HttpServletResponse response) throws UnsupportedEncodingException {
        log.info("导出Excel报表接口: ");
        // 1. 定义原始文件名（中文）
        String originalFileName = "运营数据报表_" + System.currentTimeMillis() + ".xlsx";
        // 2. URL编码：将中文转为ASCII字符（符合ISO-8859-1规则）
        String encodedFileName = URLEncoder.encode(originalFileName, StandardCharsets.UTF_8.name())
                .replaceAll("\\+", "%20"); // 替换空格编码，避免解析异常

        // 3. 核心修正：仅设置filename*，不设置filename（适配Tomcat 10+）
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        // 关键：仅保留filename*，值为 utf-8'' + 编码后的文件名（全ASCII字符）
        response.setHeader("Content-Disposition",
                "attachment; filename*=utf-8''" + encodedFileName);
        //业务核心
        reportServiceImpl.export(response);
    }
}
