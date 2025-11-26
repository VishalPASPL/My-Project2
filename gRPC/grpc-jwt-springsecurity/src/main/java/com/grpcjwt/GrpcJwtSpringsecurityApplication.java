package com.grpcjwt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GrpcJwtSpringsecurityApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(GrpcJwtSpringsecurityApplication.class);
        application.setRegisterShutdownHook(false); // Disable the exit code
        application.run(args);
    }
}