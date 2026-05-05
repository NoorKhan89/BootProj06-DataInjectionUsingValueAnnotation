package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.nt.beans.HotelInfo;

@SpringBootApplication
public class BootProj06DataInjectionUsingValueAnnotationApplication {

	public static void main(String[] args) {
		// get IOC Container
	ApplicationContext ctx = SpringApplication.run(BootProj06DataInjectionUsingValueAnnotationApplication.class, args);
	// get the main spring bean class object
	
	HotelInfo info =ctx.getBean("hotel",HotelInfo.class);
	System.out.println(info);
	System.out.println("BillAmount After discount :: "+ info.calucateDiscount(200.0f));
	}

}
