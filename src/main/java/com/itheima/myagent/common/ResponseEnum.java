package com.itheima.myagent.common;

import lombok.Getter;

@Getter
public enum ResponseEnum {

    SUCCESS(0, "ok"),
    Error(500,"系统错误");
    /**
     * 状态码
     */

    private final int code;

    /**
     * 信息
     */
    private final String message;

    ResponseEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }


}
