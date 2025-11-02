package com.juancuero.output.feign.config;

import feign.Logger;
import feign.Retryer;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static java.util.concurrent.TimeUnit.SECONDS;

@Configuration
@EnableFeignClients(basePackages = "com.juancuero.output.feign")
public class FeignConfig {

    @Bean
    public Retryer retryer() {
        return new Retryer.Default(200, SECONDS.toMillis(2), 3);
    }

    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.BASIC;
    }
}
