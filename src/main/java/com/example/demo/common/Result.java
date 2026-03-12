package com.example.demo.common;

/**
 * 全局统一响应体
 * @param <T> 响应数据类型，泛型适配任意数据
 */
public class Result<T> {
    // 状态码：200-成功，500-系统异常，400-参数错误
    private Integer code;
    // 提示信息
    private String msg;
    // 核心返回数据
    private T data;

    // 私有构造，仅通过静态方法创建对象
    private Result() {}
    private Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // ******************* 成功响应静态方法 *******************
    // 成功：无数据，默认提示“操作成功”
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }
    // 成功：带数据，默认提示“操作成功”
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }
    // 成功：带信息+数据
    public static <T> Result<T> success(String msg, T data) {
        return new Result<>(200, msg, data);
    }

    // ******************* 失败响应静态方法 *******************
    // 失败：无数据，默认提示“操作失败”，状态码500
    public static <T> Result<T> error() {
        return new Result<>(500, "操作失败", null);
    }
    // 失败：带提示信息，状态码500
    public static <T> Result<T> error(String msg) {
        return new Result<>(500, msg, null);
    }
    // 失败：带状态码+提示信息
    public static <T> Result<T> error(Integer code, String msg) {
        return new Result<>(code, msg, null);
    }

    // Getter和Setter方法（SpringJSON序列化需要）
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
}