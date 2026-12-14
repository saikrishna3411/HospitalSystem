package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;

import com.component.Hosptial;

@SpringBootApplication
@EnableConfigurationProperties
public class SpringBootProject04HospitalApplication {



	

	public static void main(String[] args) {
		System.out.println("Hi Maven");
		ApplicationContext context=SpringApplication.run(SpringBootProject04HospitalApplication.class, args);
		
		Hosptial bean = context.getBean("hosptial", Hosptial.class);
		System.out.println(bean);
		System.out.println(10+20);
	}

}
