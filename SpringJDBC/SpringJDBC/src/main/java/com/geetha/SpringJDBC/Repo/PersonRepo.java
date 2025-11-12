package com.geetha.SpringJDBC.Repo;

import java.util.*;

import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import com.geetha.SpringJDBC.model.Person;

@Repository
public class PersonRepo {
	
	private JdbcTemplate template;
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void save(Person p) {
		System.out.println("Added");
	}
	public List<Person> findall(){
		return new ArrayList<Person>();
		
	}

}
