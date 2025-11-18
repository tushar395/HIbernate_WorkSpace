package com.city;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Tushars_City")
public class City_Tushar {
	@Id
	
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="id")
	int id;
	@Column(name="name")
	
	String name;
	@Column(name="CountryCode")
	int  CountryCode;
	@Column(name="District")
	String District ;
	@Column(name="Population")
	int Population;
	
	public City_Tushar(){
		
		
	}
	
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getCountryCode() {
		return CountryCode;
	}
	public void setCountryCode(int countryCode) {
		CountryCode = countryCode;
	}
	public String getDistrict() {
		return District;
	}
	public void setDistrict(String district) {
		District = district;
	}
	public int getPopulation() {
		return Population;
	}
	public void setPopulation(int population) {
		Population = population;
	}
	public City_Tushar(int id, String name, int countryCode, String district, int population) {
		
		this.id = id;
		this.name = name;
		CountryCode = countryCode;
		District = district;
		Population = population;
	}
	
	
	
}
