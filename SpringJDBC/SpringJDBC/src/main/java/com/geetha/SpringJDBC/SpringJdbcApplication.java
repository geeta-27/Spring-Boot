package com.geetha.SpringJDBC;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

import com.geetha.SpringJDBC.Repo.PersonRepo;
import com.geetha.SpringJDBC.model.Person;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJdbcApplication.class, args);
		 
		Person p=context.getBean(Person.class);
		p.setId(10002);
		p.setName("Munna");
		p.setGender("Male");
		
		PersonRepo repo=context.getBean(PersonRepo.class);
		repo.save(p);
		System.out.println(repo.findall());
	}

}
