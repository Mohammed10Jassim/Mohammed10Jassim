/*
 *   Copyright (c) 2026 
 *   All rights reserved.
 */
package com.rkt.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "getAuditorAware")
@EnableScheduling
public class TimeSheetApplication extends SpringBootServletInitializer {

	public static void main(String[] args)  {
		SpringApplication.run(TimeSheetApplication.class, args);
	}

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(TimeSheetApplication.class);

    }
}
