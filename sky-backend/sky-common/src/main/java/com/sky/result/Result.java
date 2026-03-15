package com.sky.result;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sky.constant.HttpStatus;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

/**
 * 从若以的AjaxResult移植过来
 * 为了增加api文档的数据展示，增加泛型
 * @updateTime 2025-12-13
 * @version 1.0
 * @param <T>
 */
@Schema(description = "统一数据返回格式")
public class Result<T> implements Serializable {
    @Serial
    @JsonIgnore
    private static final long serialVersionUID = 1L;

    @Schema(description = "状态码")
    private Integer code;
    @Schema(description = "消息")
    private String msg;
    @Schema(description = "数据")
    private T data;

    public Result() {
    }

    public Result(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    /**
     * 返回成功消息
     *
     * @return 成功消息
     */
    public static Result<Object> success()
    {
        return Result.success("操作成功");
    }

    /**
     * 返回成功数据
     *
     * @return 成功消息
     */
    public static <F> Result<F> success(F data)
    {
        return Result.success("操作成功", data);
    }

    /**
     * 返回成功消息
     *
     * @param msg 返回内容
     * @return 成功消息
     */
    public static Result<Object> success(String msg)
    {
        return Result.success(msg, null);
    }

    /**
     * 返回成功消息
     *
     * @param msg 返回内容
     * @param data 数据对象
     * @return 成功消息
     */
    public static <F> Result<F> success(String msg, F data)
    {
        return new Result<F>(HttpStatus.SUCCESS, msg, data);
    }

    /**
     * 返回警告消息
     *
     * @param msg 返回内容
     * @return 警告消息
     */
    public static Result<Object> warn(String msg)
    {
        return Result.warn(msg, null);
    }

    /**
     * 返回警告消息
     *
     * @param msg 返回内容
     * @param data 数据对象
     * @return 警告消息
     */
    public static <F> Result<F> warn(String msg, F data)
    {
        return new Result<F>(HttpStatus.WARN, msg, data);
    }

    /**
     * 返回错误消息
     *
     * @return 错误消息
     */
    public static Result<Object> error()
    {
        return Result.error("操作失败");
    }

    /**
     * 返回错误消息
     *
     * @param msg 返回内容
     * @return 错误消息
     */
    public static Result<Object> error(String msg)
    {
        return Result.error(msg, null);
    }

    /**
     * 返回错误消息
     *
     * @param msg 返回内容
     * @param data 数据对象
     * @return 错误消息
     */
    public static <F> Result<F> error(String msg, F data)
    {
        return new Result<F>(HttpStatus.ERROR, msg, data);
    }

    /**
     * 返回错误消息
     *
     * @param code 状态码
     * @param msg 返回内容
     * @return 错误消息
     */
    public static Result<Object> error(int code, String msg)
    {
        return new Result<>(code, msg, null);
    }

    /**
     * 是否为成功消息
     *
     * @return 结果
     */
    @Hidden
    @JsonIgnore
    public boolean isSuccess()
    {
        return Objects.equals(HttpStatus.SUCCESS, code);
    }

    /**
     * 是否为警告消息
     *
     * @return 结果
     */
    @Hidden
    @JsonIgnore
    public boolean isWarn()
    {
        return Objects.equals(HttpStatus.WARN, code);
    }

    /**
     * 是否为错误消息
     *
     * @return 结果
     */
    @Hidden
    @JsonIgnore
    public boolean isError()
    {
        return Objects.equals(HttpStatus.ERROR, code);
    }

    //
    //
    //
    //


    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Result{" +
                "code=" + code +
                ", msg='" + msg + '\'' +
                ", data=" + data +
                '}';
    }
}
