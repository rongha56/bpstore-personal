package com.bp.bpstore.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "jwt") // application.yml의 jwt 섹션 값 자동으로 매핑
public class JwtConfig {

    private String secret;
    private long expiration;

}
