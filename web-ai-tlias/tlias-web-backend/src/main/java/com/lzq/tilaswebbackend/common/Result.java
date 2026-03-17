package com.lzq.tilaswebbackend.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Result<T> {
    private Integer code;   // 状态码
    private String msg;     // 错误信息
    private T data;         // 数据

    public Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // 创建成功结果
    public static <T> Result<T> success(T data) {
        return new Result<>(1, "success", data);
    }

    // 创建成功结果
    public static Result<Void> success() {
        return new Result<>(1, "success", null);
    }

    // 创建失败结果
    public static <T> Result<T> error(String msg) {
        return new Result<>(0, msg, null);
    }
}

