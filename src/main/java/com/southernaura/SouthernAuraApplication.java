package com.southernaura;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/** Spring Boot entry point for the Southern Aura executable WAR. */
@SpringBootApplication
public class SouthernAuraApplication extends SpringBootServletInitializer {
    public static void main(String[] args) {
        SpringApplication.run(SouthernAuraApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(SouthernAuraApplication.class);
    }
}
