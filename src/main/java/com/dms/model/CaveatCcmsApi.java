package com.dms.model;

import javax.annotation.Generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties
@JsonInclude(JsonInclude.Include.NON_NULL)
@Generated("org.jsonschema2pojo")
public class CaveatCcmsApi {
	

	@JsonProperty("Caveat_No")
	String Caveat_No;
	
	
	@JsonProperty("Caveat_Year")
	 String Caveat_Year;
	
	@JsonProperty("msg")
	 String msg;
	
	


	public String getMsg() {
		return msg;
	}


	public void setMsg(String msg) {
		this.msg = msg;
	}


	public String getCaveat_No() {
		return Caveat_No;
	}


	public void setCaveat_No(String caveat_No) {
		Caveat_No = caveat_No;
	}


	public String getCaveat_Year() {
		return Caveat_Year;
	}


	public void setCaveat_Year(String caveat_Year) {
		Caveat_Year = caveat_Year;
	}
	
	

}
