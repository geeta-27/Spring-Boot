package com.example.Webapp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeCTRL 
{
	@RequestMapping("home")
	public ModelAndView home(Man man) 
	{
		ModelAndView mv = new ModelAndView();
		mv.addObject("obj", man);
		mv.setViewName("Home");
		return mv;
	}

}
