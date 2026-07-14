package com.equinix.platform.u20241d185;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class EquinixMasterApplication {

    public static void main(String[] args) {
        SpringApplication.run(EquinixMasterApplication.class, args);
    }

}
