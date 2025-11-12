package com.JPA.BootJPA.CTRL;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.JPA.BootJPA.data.RandomguyRepo;
import com.JPA.BootJPA.model.Randomguy;

//@Controller
@RestController //It will replace the @ResponseBody and working Restful API(JSon and XML)
public class RandomguyCTRL {
	
	@Autowired
	RandomguyRepo repo;
	
	@RequestMapping("front")
	public String home()
	{
		return "Front.jsp";
	}
//	@RequestMapping("/addRandomguy")             // Wait for a while
//	public String addRandomguy(Randomguy randomguy)
//	{
//		repo.save(randomguy);
//		return "Front.jsp";
//	}
	
	
	//@RequestMapping("/getRandomguy")
//	public ModelAndView getRandomguy(@RequestParam int id)
//	{
//		ModelAndView mv=new ModelAndView("FrontShow.jsp");
//		Randomguy randomguy=repo.findById(id).orElse(new Randomguy());
//		
//		System.out.println(repo.findByGender("Male"));
//		System.out.println(repo.findByIdGreaterThan(102));
//		
//		System.out.println(repo.findByNameSorted("Queen"));
//		
//		mv.addObject(randomguy);
//		return mv;
//	}
	
	
////	In url web browser we are fetching all members of randomguys
//	@RequestMapping("/randomguys")
//	@ResponseBody
//	public String getRandomguy()
//	{
//		return repo.findAll().toString();
//	}
//	
////	In url web browser we are fetching particular members of randomguys
//	@RequestMapping("/randomguy/{id}")
//	@ResponseBody
//	public String getRandomguy(@PathVariable("id")int id)
//	{
//		return repo.findById(id).toString();
//	}
	
	
////It is will write in JSON format, Here "Jackson-core" is responsible i,e. Maven Dependencies
	//@RequestMapping(path="/randomguys", produces = {"application/xml"}) //Now we restricted using JSON format, when it is printing by default 
	                                                                      //Also restricted for all not for single randomguy
	
////It is will write in JSON and XMl both format
//	@RequestMapping("/randomguys")
//	@ResponseBody 
//	public List<Randomguy> getRandomguys()
//	{
//		return repo.findAll();
//	}
	@RequestMapping("/randomguy/{id}")
//	@ResponseBody
	public Optional<Randomguy> getRandomguy(@PathVariable("id")int id)
	{
		return repo.findById(id);
	}
	
	//Postman send/POST data using POSTMAN application
	@PostMapping("/randomguy")
//	@PostMapping(path ="/randomguy", consumes= {"application/json"})// Consumes only JSON file/format
	public Randomguy addRandomguy(Randomguy randomguy) //@RequestBody is for RAW data sending
	{
		repo.save(randomguy);
		return randomguy;
	}
	@GetMapping(path="/randomguys")
//	@ResponseBody 
	public List<Randomguy> getRandomguys()
	{
		return repo.findAll();
	}
	
	//Postman Delete data using POSTMAN application in Database Query
	@DeleteMapping("/randomguy/{id}")
	public String deleteRandomguy(@PathVariable int id)
	{
		Randomguy a= repo.getOne(id);
		repo.delete(a);
		return "deleted";
	}
	
	//Postman PUT/Update data using POSTMAN application in Database Query
	@PutMapping("/randomguy")
	public Randomguy saveorupdateRandomguy(@RequestBody Randomguy randomguy) //@RequestBody is for RAW data sending
	{
		repo.save(randomguy);
		return randomguy;
	}

}
