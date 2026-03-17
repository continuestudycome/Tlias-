package com.lzq.tliaswebmyself.common;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Result<T> {
    private Integer code;   // 状态码，1正确，0错误
    private String msg;     // 错误信息
    private T data;         // 数据

    public Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(1, null, data);
    }

    public static Result<Void> success() {
        return new Result<>(1, null, null);
    }

    public static <T> Result<T> error(String msg) {
        return new Result<>(0, msg, null);
    }
}
