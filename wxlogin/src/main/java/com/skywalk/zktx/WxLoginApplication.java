package com.skywalk.zktx;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableDiscoveryClient
@EnableFeignClients
@Slf4j
@SpringBootApplication
public class WxLoginApplication {

    public static void main(String[] args) {
        SpringApplication.run(WxLoginApplication.class, args);
        log.info("Knife4j UI界面: http://localhost:9000/doc.html\n" +
                "\n" +
                "OpenAPI JSON: http://localhost:9000/v3/api-docs");
    }

}
