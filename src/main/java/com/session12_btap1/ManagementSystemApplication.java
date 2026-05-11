package com.session12_btap1;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
public class ManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(ManagementSystemApplication.class, args);
    }

    @Bean
    public CommandLineRunner initializationWarning() {
        return args -> {
            System.out.println("\n--- HOSPITAL SYSTEM STATUS ---");
            log.info("Hospital Web Service is ready on Embedded Tomcat!");
            System.out.println("-------------------------------\n");
        };
    }
}
