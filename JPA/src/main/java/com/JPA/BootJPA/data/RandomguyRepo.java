package com.JPA.BootJPA.data;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.JPA.BootJPA.model.Randomguy;

//public interface RandomguyRepo extends CrudRepository<Randomguy, Integer> 
//{
//	List<Randomguy> findByGender(String gender);
//	
//	List<Randomguy> findByIdGreaterThan(int id);
//	
//	@Query("from Randomguy where name=?1order by name")
//	List<Randomguy> findByNameSorted(String name);
//}

public interface RandomguyRepo extends JpaRepository<Randomguy, Integer> 
{
	
}
