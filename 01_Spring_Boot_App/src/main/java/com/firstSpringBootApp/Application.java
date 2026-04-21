package com.firstSpringBootApp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.firstSpringBootApp.config.Message;

@SpringBootApplication
public class Application implements CommandLineRunner{

	public static void main(String[] args) {
		
		ConfigurableApplicationContext run = SpringApplication.run(Application.class, args);
		
//		int i = run.getBeanDefinitionCount();
//		System.out.println(i);
		
		
		Message msg = run.getBean(Message.class);
		
		System.out.println(msg.getMessage());
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Command line runner executed...");
		
	}

}
