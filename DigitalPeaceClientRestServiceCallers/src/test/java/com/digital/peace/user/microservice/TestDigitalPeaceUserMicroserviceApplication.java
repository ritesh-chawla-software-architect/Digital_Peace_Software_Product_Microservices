package com.digital.peace.user.microservice;

import org.springframework.boot.SpringApplication;

public class TestDigitalPeaceUserMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.from(DigitalPeaceUserMicroserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
