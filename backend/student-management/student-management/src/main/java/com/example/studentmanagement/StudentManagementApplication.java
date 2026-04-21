// package com.example.studentmanagement;

// import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication
// public class StudentManagementApplication {

// 	public static void main(String[] args) {
// 		SpringApplication.run(StudentManagementApplication.class, args);
// 	}

// }

package com.example.studentmanagement;

import com.example.studentmanagement.service.AppUserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class StudentManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementApplication.class, args);
	}

	@Bean
	CommandLineRunner initAdmin(AppUserService appUserService) {
		return args -> {
			appUserService.createDefaultAdminIfNotExists();
		};
	}
}