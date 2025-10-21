package com.itheima.myagent.common;

import lombok.Getter;

@Getter
public enum ResponseEnum {

    SUCCESS(200, "ok"),
    Error(500,"系统错误"),
    NOT_AUTHORIZED(403,"无权限"),

    NOT_LOGIN(401,"未登录");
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
