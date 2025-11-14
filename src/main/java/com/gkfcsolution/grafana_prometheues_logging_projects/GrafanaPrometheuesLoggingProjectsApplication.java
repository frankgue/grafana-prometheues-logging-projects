package com.gkfcsolution.grafana_prometheues_logging_projects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class GrafanaPrometheuesLoggingProjectsApplication {

	final static Logger log = LoggerFactory.getLogger(GrafanaPrometheuesLoggingProjectsApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(GrafanaPrometheuesLoggingProjectsApplication.class, args);
	}

	@GetMapping("/hello")
	public ResponseEntity<String> hello() {
		log.info("Hello endpoint was called");
		return ResponseEntity.ok("Hello World!");
		}

}
