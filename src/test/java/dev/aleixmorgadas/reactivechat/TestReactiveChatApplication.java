package dev.aleixmorgadas.reactivechat;

import org.springframework.boot.SpringApplication;

public class TestReactiveChatApplication {

    public static void main(String[] args) {
        SpringApplication.from(ReactiveChatApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
