package com.francisco.blog_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
	    "com.francisco.blog_backend",
	    "com.francisco.controlleres",
	    "com.francisco.services",
	    "com.francisco.entities",
	    "com.francisco.repositories",
	    "com.francisco.dtos"
	})
@EnableJpaRepositories("com.francisco.repositories")
@EntityScan("com.francisco.entities")
public class BlogBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogBackendApplication.class, args);
	}

}
