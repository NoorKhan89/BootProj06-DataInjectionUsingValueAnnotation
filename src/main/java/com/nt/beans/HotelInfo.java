package com.nt.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("hotel")
public class HotelInfo {
	@Value("${hotel.name}")
private String name;
	
	@Value("${hotel.id}")
private String id;
	
	@Value("${hotel.location}")
private String location;

	@Value("${customer.name}")
private String customerName;
	
	@Value("#{menu.dosaPrice+menu.idlyPrice+menu.pohaPrice+menu.vodapavPrice}")
private float billAmount;
		
	@Value("${customer.discount}")
private float discount;
	
private float finalBillAmount;

public Float calucateDiscount(float minAmount)
{
	if(billAmount >= minAmount)
		finalBillAmount=billAmount-(billAmount * discount/100.0f);
	else
		finalBillAmount= billAmount;
	return finalBillAmount;
}
	
//Get System. properties value
	@Value("${os.name}")
private String osName;
//Get env....variable value
	@Value("${Path}")
private String pathDate;
	
	// toString Methode()..................
	@Override
	public String toString() {
		return "HotelInfo [name=" + name + ", id=" + id + ", location=" + location + ", customerName=" + customerName
				+ ", billAmount=" + billAmount + ", osName=" + osName + ", pathDate=" + pathDate + "]";
	}
	
	
	

}
