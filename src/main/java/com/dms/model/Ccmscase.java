package com.dms.model;

import java.util.List;

import javax.annotation.Generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties
@JsonInclude(JsonInclude.Include.NON_NULL)
@Generated("org.jsonschema2pojo")
public class Ccmscase {
	
	@JsonProperty("Display_Caseno")
	String Display_Caseno;
	
	@JsonProperty("Reg_Case_typeName")
	String Reg_Case_typeName;
	
	@JsonProperty("Regcaseno")
	String Regcaseno;
	
	@JsonProperty("Reg_Case_year")
	String Reg_Case_year;
	

	@JsonProperty("token_number")
	String token_number;
	

	@JsonProperty("CINO")
	String CINO;
	
	
	@JsonProperty("applicationDetails")
	List<ApplicationDetails> apps;


	
	
	public String getToken_number() {
		return token_number;
	}

	public void setToken_number(String token_number) {
		this.token_number = token_number;
	}

	public String getCINO() {
		return CINO;
	}

	public void setCINO(String cINO) {
		CINO = cINO;
	}

	public List<ApplicationDetails> getApps() {
		return apps;
	}

	public void setApps(List<ApplicationDetails> apps) {
		this.apps = apps;
	}

	public String getDisplay_Caseno() {
		return Display_Caseno;
	}

	public void setDisplay_Caseno(String display_Caseno) {
		Display_Caseno = display_Caseno;
	}

	public String getReg_Case_typeName() {
		return Reg_Case_typeName;
	}

	public void setReg_Case_typeName(String reg_Case_typeName) {
		Reg_Case_typeName = reg_Case_typeName;
	}

	public String getRegcaseno() {
		return Regcaseno;
	}

	public void setRegcaseno(String regcaseno) {
		Regcaseno = regcaseno;
	}

	public String getReg_Case_year() {
		return Reg_Case_year;
	}

	public void setReg_Case_year(String reg_Case_year) {
		Reg_Case_year = reg_Case_year;
	}
	
	

}
