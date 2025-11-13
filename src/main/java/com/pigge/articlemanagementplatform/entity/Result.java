package com.pigge.articlemanagementplatform.entity;


//统一响应结果

import com.pigge.articlemanagementplatform.constant.HttpStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private Integer code;//业务状态码  0-成功  1-失败
    private String message;//提示信息
    private T data;//响应数据

    /**
     * 快速返回操作成功响应结果(带响应数据)
     *
     * @param data 响应数据
     * @param <E>  响应数据类型
     * @return 操作成功响应结果
     */
    public static <E> Result<E> success(E data) {
        return new Result<>(HttpStatus.SUCCESS, "操作成功", data);
    }

    /**
     * 快速返回操作成功响应结果(不带响应数据)
     *
     * @return 操作成功响应结果
     */
    public static Result success() {
        return new Result(HttpStatus.SUCCESS, "操作成功", null);
    }

    /**
     * 快速返回操作失败响应结果(带响应数据)
     *
     * @param code    业务状态码
     * @param message 提示信息
     * @param <E>     响应数据类型
     * @return 操作失败响应结果
     */
    public static <E> Result<E> error(int code, String message) {

        return new Result(code, message, null);
    }
}
