package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.entity.userEntity;
import com.example.repository.userRepo;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		userRepo repo = context.getBean(userRepo.class);
		
		userEntity entity = new userEntity();
		entity.setUserId(101);
		entity.setUserName("Rajeev");
		entity.setUserSal(67000.00);
		
	     repo.save(entity);
		System.out.println(entity);
		
		
	}

}
