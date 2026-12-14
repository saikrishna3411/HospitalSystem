package com.component;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties("hospital")
public class Hosptial {
	 
	public Hosptial() {
		// TODO Auto-generated constructor stub
	}
	
	private static int hospitalCode=100;
	private String hospitalName;
	private List<String> listOfTreatment;
	private String contactPerson;
	private String contactNumber;
	private String location;
	
	public Hosptial(String hospitalName, List<String> listOfTreatment, String contactPerson, String contactNumber,
			String location) {
		super();
		this.hospitalName = hospitalName;
		this.listOfTreatment = listOfTreatment;
		this.contactPerson = contactPerson;
		this.contactNumber = contactNumber;
		this.location = location;
		hospitalCode++;
	}
	
	

}
