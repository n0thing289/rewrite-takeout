package com.sky.controller.user;

import com.github.pagehelper.PageInfo;
import com.sky.constant.MessageConstant;
import com.sky.domain.dto.HistoryOrdersPageQueryDTO;
import com.sky.domain.dto.OrderCancelDTO;
import com.sky.domain.dto.OrderSubmitDTO;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.domain.vo.OrderPaymentVO;
import com.sky.domain.vo.OrderSubmitVO;
import com.sky.domain.vo.OrderVO;
import com.sky.result.Result;
import com.sky.service.OrderDetailService;
import com.sky.service.OrdersService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController("userOrderController")
@RequestMapping("/user/order")
@Tag(name = "C端-订单接口")
@Slf4j
public class OrderController {

    @Resource
    private OrdersService ordersServiceImpl;
    @Resource
    private OrderDetailService orderDetailServiceImpl;

    /**
     * 催单
     *
     * @param id
     * @return
     */
    @GetMapping("/reminder/{id}")
    @Operation(summary = "催单")
    public Result<?> reminder(@PathVariable Long id) {
        log.info("催单: 订单id={}", id);
        //TODO 催单这里，我code要特殊，data应该也是传一个订单id这样前端才知道催哪个单，而且这是从用户端发过来的请求，要返回给工作台！！ws技术！
        return new Result<>(100, null, id);
    }

    @PostMapping("/repetition/{id}")
    @Operation(summary = "再来一单")
    public Result<?> repetition(@PathVariable Long id) {
        //TODO 再来一单，解析一个订单id所包含的数据，添加到购物车中
        log.info("再来一单: 订单id={}", id);
        return Result.success();
    }

    /**
     * 历史订单查询
     *
     * @param dto
     * @return
     */
    @GetMapping("/historyOrders")
    @Operation(summary = "历史订单查询")
    public Result<BasePageQueryVO<OrderVO>> historyOrders(HistoryOrdersPageQueryDTO dto) {
        log.info("历史订单查询: {}", dto);
        PageInfo<OrderVO> info = ordersServiceImpl.historyOrders(dto);
        BasePageQueryVO<OrderVO> vo = new BasePageQueryVO<>(info.getTotal(), info.getList());
        return Result.success(vo);
    }

    /**
     * 取消订单
     *
     * @param id
     * @return
     */
    @PutMapping("/cancel/{id}")
    @Operation(summary = "取消订单")
    public Result<?> cancelOrder(@PathVariable Long id) {
        log.info("取消订单: id={}", id);
        OrderCancelDTO dto = new OrderCancelDTO(id, MessageConstant.CUSTOM_CANCEL_ORDER);
        ordersServiceImpl.cancel(dto);
        return Result.success();
    }

    /**
     * 查询订单详情
     *
     * @param id
     * @return
     */
    @GetMapping("/orderDetail/{id}")
    @Operation(summary = "查询订单详情")
    public Result<?> orderDetail(@PathVariable Long id) {
        log.info("查询订单详情: id={}", id);
        OrderVO orderVO = ordersServiceImpl.details(id);
        return Result.success(orderVO);
    }

    /**
     * 用户下单
     * @param dto
     * @return
     */
    @PostMapping("/submit")
    @Operation(description = "用户下单")
    public Result<?> submit(@RequestBody OrderSubmitDTO dto) {
        log.info("用户下单: {}", dto);
        OrderSubmitVO orderSubmitVO = ordersServiceImpl.submit(dto);
        return Result.success(orderSubmitVO);
    }

    /**
     * 订单支付
     * @return
     */
    @PutMapping("/payment")
    @Operation(description = "订单支付")
    public Result<?> payment(@RequestBody String orderNumber, @RequestBody Integer paymethod){
        OrderPaymentVO vo = ordersServiceImpl.payment(orderNumber, paymethod);
        return Result.success(vo);
    }
}
