package com.geetha.SpringAnnotation;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class Meditek implements MobileProcessor {

	
	public void process() {
		// TODO Auto-generated method stub
		System.out.println("World's second Largest processor!");

	}

}
