package com.example.fetchrecord;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
@EnableAsync
public class FetchRecordApplication {

    public static void main(String[] args) {
//        System.setProperty("io.netty.resolver.dns.use-native-dns", "true");
        SpringApplication.run(FetchRecordApplication.class, args);
    }
}


