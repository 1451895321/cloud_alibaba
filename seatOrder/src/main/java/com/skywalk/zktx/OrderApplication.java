package com.skywalk.zktx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableDiscoveryClient
@EnableFeignClients
@SpringBootApplication
public class OrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderApplication.class, args);

        System.out.println("项目启动成功!");
        System.out.println("Swagger UI: http://localhost:9091/swagger-ui.html");
        System.out.println("Knife4j UI: http://localhost:9091/doc.html");
    }

}
