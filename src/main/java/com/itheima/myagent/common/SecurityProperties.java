package com.itheima.myagent.common;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


@Component
@ConfigurationProperties("jwt")
@Data
public class SecurityProperties {
    private Long expiration;
    private String secret;

}
