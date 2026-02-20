package com.digital.peace.user.microservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class DigitalPeaceUserMicroserviceApplicationTests {

    @Test
    void contextLoads() {
    }

}
