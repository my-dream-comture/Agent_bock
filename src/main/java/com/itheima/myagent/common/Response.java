package com.itheima.myagent.common;

import java.io.Serializable;
import lombok.Data;

/**
 * 统一返回类
 *
 */
@Data
public class Response<T> implements Serializable {

    private int code;

    private T data;

    private String message;

    public Response(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public Response(ResponseEnum code, T data) {
        this(code.getCode(), data, code.getMessage());
    }

    public Response(ResponseEnum code) {
        this(code, null);
    }



}
