package com.skywalk.zktx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableDiscoveryClient
@EnableFeignClients
@SpringBootApplication
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);


        System.out.println("项目启动成功!");
        System.out.println("Swagger UI: http://localhost:9093/swagger-ui.html");
        System.out.println("Knife4j UI: http://localhost:9093/doc.html");
    }

}
