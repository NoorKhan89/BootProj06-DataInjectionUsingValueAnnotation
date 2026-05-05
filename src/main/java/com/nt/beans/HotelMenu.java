package com.nt.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("menu")
public class HotelMenu {

	@Value("${menu.dosa}")
	public float dosaPrice;
	
	@Value("${menu.idly}")
	public float idlyPrice;
	
	@Value("${menu.poha}")
	public float pohaPrice;
	
	@Value("${menu.vodapav}")
	public float vodapavPrice;
	
	
	
}
