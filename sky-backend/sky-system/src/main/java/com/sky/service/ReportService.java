package com.sky.service;

import com.sky.domain.dto.report.DataOverViewQueryDTO;
import com.sky.domain.vo.report.OrdersStatisticsVO;
import com.sky.domain.vo.report.Top10StatisticVO;
import com.sky.domain.vo.report.TurnoverStatisticVO;
import com.sky.domain.vo.report.UserStatisticVO;
import jakarta.servlet.http.HttpServletResponse;

public interface ReportService {
    /**
     * top10
     * @param dto
     * @return
     */
    Top10StatisticVO top10(DataOverViewQueryDTO dto);

    /**
     * 用户统计接口业务
     * @param dto
     * @return
     */
    UserStatisticVO userStatistics(DataOverViewQueryDTO dto);

    /**
     * 营业额接口业务
     * @param dto
     * @return
     */
    TurnoverStatisticVO turnoverStatistics(DataOverViewQueryDTO dto);

    /**
     * 订单统计接口业务
     * @param dto
     * @return
     */
    OrdersStatisticsVO ordersStatistics(DataOverViewQueryDTO dto);

    /**
     * 导出Excel报表接口业务
     * @param response
     */
    void export(HttpServletResponse response);



}
