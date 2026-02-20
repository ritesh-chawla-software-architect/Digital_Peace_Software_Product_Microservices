package com.digital.peace.db.transactions.appn;

import org.springframework.boot.SpringApplication;

public class TestDigitalPeaceDbTransactionsAppnApplication {

    public static void main(String[] args) {
        SpringApplication.from(DigitalPeaceDbTransactionsAppnApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
