package com.geetha.SpringAnnotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
//Spring Annotations
public class App 
{
    public static void main( String[] args )
    {
//        System.out.println( "Hello World!" );
    	
//    	Samsung s=new Samsung();   This is not a dependency injection
//    	s.config();
    	
    	ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
    	
    	Samsung s=context.getBean(Samsung.class);
    	s.config();
    }
}
