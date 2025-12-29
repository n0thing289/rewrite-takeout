package com.sky.controller.admin;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sky.constant.StatusConstant;
import com.sky.domain.entity.Dish;
import com.sky.domain.entity.Orders;
import com.sky.domain.entity.Setmeal;
import com.sky.domain.entity.User;
import com.sky.domain.vo.BusinessVO;
import com.sky.domain.vo.DishOverViewVO;
import com.sky.domain.vo.OrderOverViewVO;
import com.sky.domain.vo.SetmealOverViewVO;
import com.sky.result.Result;
import com.sky.service.DishService;
import com.sky.service.OrdersService;
import com.sky.service.SetmealService;
import com.sky.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/admin/workspace")
@Tag(name = "工作台", description = "工作台接口")
@Slf4j
public class WorkSpaceController {

    @Resource
    private UserService userService;
    @Resource
    private OrdersService ordersService;
    @Resource
    private SetmealService setmealService;
    @Resource
    private DishService dishService;

    /**
     * 查询今日运营数据
     *
     * @return
     */
    @GetMapping("/businessData")
    @Operation(summary = "查询今日运营数据")
    public Result<BusinessVO> businessData() {
        log.info("查询今日运营数据");
        //新增用户数
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start = now.withHour(0).withMinute(0).withSecond(0);
        LocalDateTime end = now.withHour(23).withMinute(59).withSecond(59);
        BaseMapper<User> userMapper = userService.getBaseMapper();
        Long newUsers = userMapper.selectCount(Wrappers.lambdaQuery(User.class)
                .between(User::getCreateTime, start, end));
        //订单完成率
        BaseMapper<Orders> ordersMapper = ordersService.getBaseMapper();
        List<Orders> ordersList = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                .select(Orders::getId, Orders::getStatus, Orders::getAmount, Orders::getUserId)
                .between(Orders::getOrderTime, start, end));//当天的全部订单
        List<Orders> completedOrdersList = ordersList.stream()
                .filter(orders -> Orders.Status.COMPLETED.equals(orders.getStatus()))
                .toList();
        if (ObjectUtils.isEmpty(ordersList)) {
            BusinessVO vo = new BusinessVO();
            //新增用户数
            vo.setNewUsers(newUsers);
            //订单完成率
            vo.setOrderCompletionRate(new BigDecimal(0));//订单完成率为0
            //营业额
            vo.setTurnover(new BigDecimal(0));
            //平均客单价
            vo.setUnitPrice(new BigDecimal(0));
            //有效订单数
            vo.setValidOrderCount(0L);
            return Result.success(vo);
        }
        double i = completedOrdersList.size() / Double.parseDouble(ordersList.size() + "");
        BigDecimal orderCompletionRate = new BigDecimal(i);
        orderCompletionRate = orderCompletionRate.setScale(2, RoundingMode.DOWN);
        //营业额
        BigDecimal turnover = new BigDecimal(0);
        for (Orders completedOrder : completedOrdersList) {
            turnover = turnover.add(completedOrder.getAmount());
        }
        turnover = turnover.setScale(2, RoundingMode.DOWN);
        //平均客单价
        //1. 计算顾客总数 比如今天就一个顾客下2单，一单10块钱，营业额20块钱，平均客单价就是20/1=20
        List<Long> customList = completedOrdersList.stream()
                .map(completedOrder -> completedOrder.getUserId())
                .distinct()
                .toList();
        //2. 计算平均客单价
        BigDecimal unitPrice = BigDecimal.valueOf(turnover.doubleValue() / customList.size());
        unitPrice = unitPrice.setScale(2, RoundingMode.DOWN);
        //有效订单数
        int validOrderCount = ordersList.stream()
                .filter(order ->
                        //有效订单 = !待付款 && !已取消 && !拒单 && !退款
                        !order.getStatus().equals(Orders.Status.PENDING_PAYMENT) &&
                                !order.getStatus().equals(Orders.Status.CANCELLED) &&
                                !order.getStatus().equals(Orders.Status.REJECT) &&
                                !order.getStatus().equals(Orders.Status.REFUND))
                .toList()
                .size();
        //构造vo
        BusinessVO vo = new BusinessVO();
        vo.setNewUsers(newUsers);
        vo.setOrderCompletionRate(orderCompletionRate);
        vo.setTurnover(turnover);
        vo.setUnitPrice(unitPrice);
        vo.setValidOrderCount((long) validOrderCount);
        return Result.success(vo);
    }

    /**
     * 查询套餐总览
     *
     * @return
     */
    @GetMapping("/overviewSetmeals")
    @Operation(summary = "查询套餐总览")
    public Result<SetmealOverViewVO> overviewSetmeals() {
        log.info("查询套餐总览");
        //查询setmeal
        BaseMapper<Setmeal> setmealMapper = setmealService.getBaseMapper();
        List<Setmeal> setmeals = setmealMapper.selectList(Wrappers.lambdaQuery(Setmeal.class)
                .select(Setmeal::getId, Setmeal::getStatus));
        //已停售套餐数量
        int discontinued = setmeals.stream()
                .filter(setmeal -> setmeal.getStatus().equals(StatusConstant.DISABLE))
                .toList()
                .size();
        //已启售套餐数量
        int sold = setmeals.stream()
                .filter(setmeal -> setmeal.getStatus().equals(StatusConstant.ENABLE))
                .toList()
                .size();
        //构造vo
        SetmealOverViewVO vo = new SetmealOverViewVO();
        vo.setDiscontinued((long) discontinued);
        vo.setSold((long) sold);
        return Result.success(vo);
    }

    /**
     * 查询菜品总览
     *
     * @return
     */
    @GetMapping("/overviewDishes")
    @Operation(summary = "查询菜品总览")
    public Result<DishOverViewVO> overviewDishes() {
        log.info("查询菜品总览");
        //查询dish
        BaseMapper<Dish> dishMapper = dishService.getBaseMapper();
        List<Dish> dishList = dishMapper.selectList(Wrappers.lambdaQuery(Dish.class)
                .select(Dish::getId, Dish::getStatus));
        //已停售菜品数量
        int discontinued = dishList.stream()
                .filter(dish -> dish.getStatus().equals(StatusConstant.DISABLE))
                .toList()
                .size();
        //已启售菜品数量
        int sold = dishList.stream()
                .filter(dish -> dish.getStatus().equals(StatusConstant.ENABLE))
                .toList()
                .size();
        //vo
        DishOverViewVO vo = new DishOverViewVO();
        vo.setDiscontinued((long) discontinued);
        vo.setSold((long) sold);
        return Result.success(vo);
    }

    /**
     * 查询订单管理数据
     * @return
     */
    @GetMapping("/overviewOrders")
    @Operation(summary = "查询订单管理数据")
    public Result<OrderOverViewVO> overviewOrders() {
        log.info("查询订单管理数据");
        //查询orders
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start = now.withHour(0).withMinute(0).withSecond(0);
        LocalDateTime end = now.withHour(23).withMinute(59).withSecond(59);
        BaseMapper<Orders> orderMapper = ordersService.getBaseMapper();
        List<Orders> ordersList = orderMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                .select(Orders::getId, Orders::getStatus)
                .between(Orders::getOrderTime, start, end));
        //已取消数量
        int cancelledOrders = ordersList.stream()
                .filter(orders -> orders.getStatus().equals(Orders.Status.CANCELLED))
                .toList()
                .size();
        //已完成数量
        int completedOrders = ordersList.stream()
                .filter(orders -> orders.getStatus().equals(Orders.Status.COMPLETED))
                .toList()
                .size();
        //待派送数量
        int deliveredOrders = ordersList.stream()
                .filter(orders -> orders.getStatus().equals(Orders.Status.CONFIRMED))
                .toList()
                .size();
        //待接单数量
        int waitingOrders = ordersList.stream()
                .filter(orders -> orders.getStatus().equals(Orders.Status.TO_BE_CONFIRMED))
                .toList()
                .size();
        //vo
        OrderOverViewVO vo = new OrderOverViewVO();
        vo.setAllOrders((long) ordersList.size());
        vo.setCancelledOrders((long) cancelledOrders);
        vo.setCompletedOrders((long) completedOrders);
        vo.setDeliveredOrders((long) deliveredOrders);
        vo.setWaitingOrders((long) waitingOrders);
        return Result.success(vo);
    }
}
