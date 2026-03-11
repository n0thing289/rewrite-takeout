package com.sky.constant;

/**
 * 信息提示常量类
 */
public class MessageConstant {

    public static final String ALREADY_EXISTS = "已存在";
    //Employee/User
    public static final String PASSWORD_ERROR = "密码错误";
    public static final String ACCOUNT_NOT_FOUND = "账号不存在";
    public static final String ACCOUNT_LOCKED = "账号被锁定";
    public static final String UNKNOWN_ERROR = "未知错误";
    public static final String USER_NOT_LOGIN = "用户未登录";
    public static final String PASSWORD_EDIT_FAILED = "密码修改失败";

    public static final String SHOPPING_CART_IS_NULL = "购物车数据为空，不能下单";
    public static final String ADDRESS_BOOK_IS_NULL = "用户地址为空，不能下单";
    public static final String LOGIN_FAILED = "登录失败";
    public static final String UPLOAD_FAILED = "文件上传失败";
    public static final String SETMEAL_ENABLE_FAILED = "套餐内包含未启售菜品，无法启售";

    public static final String DISH_ON_SALE = "起售中的菜品不能删除";
    public static final String SETMEAL_ON_SALE = "起售中的套餐不能删除";
    public static final String DISH_BE_RELATED_BY_SETMEAL = "当前菜品关联了套餐,不能删除";
    public static final String ORDER_STATUS_ERROR = "订单状态错误";
    public static final String ORDER_NOT_FOUND = "订单不存在";
    public static final String TOKEN_VERIFY_FAIL = "token验证失败";
    public static final String PARAM_VALID_FAIL = "参数校验失败";
    public static final String PRIMARY_KEY_ID_NOT_FOUND = "缺少主键";
    public static final String CANNOT_EDIT_ADMIN_ACCOUNT = "普通员工不允许修改管理员账号信息";
    //Category
    public static final String CURRENT_FIELD_NOT_DUPLICATE = "当前字段不允许重复!";
    public static final String CATEGORY_BE_RELATED_BY_SETMEAL = "当前分类关联了套餐,不能删除";
    public static final String CATEGORY_BE_RELATED_BY_DISH = "当前分类关联了菜品,不能删除";
    public static final String PRIMARY_KEY_ID_NOT_DUPLICATE = "主键id不能重复";

    //cancel order
    public static final String CUSTOM_CANCEL_ORDER = "用户取消订单";
    public static final String ORDER_OVERTIME_AUTO_CANCEL = "订单超时,自动取消";

}