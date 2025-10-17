package com.dms.model;

import javax.annotation.Generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties
@JsonInclude(JsonInclude.Include.NON_NULL)
@Generated("org.jsonschema2pojo")
public class ApplicationDetails {
	
	
	@JsonProperty("ia_filno")
	String ia_filno;
	
	@JsonProperty("ia_filyear")
	String ia_filyear;
	
	@JsonProperty("Aplication_type_name")
	String Aplication_type_name;

	public String getIa_filno() {
		return ia_filno;
	}

	public void setIa_filno(String ia_filno) {
		this.ia_filno = ia_filno;
	}

	public String getIa_filyear() {
		return ia_filyear;
	}

	public void setIa_filyear(String ia_filyear) {
		this.ia_filyear = ia_filyear;
	}

	public String getAplication_type_name() {
		return Aplication_type_name;
	}

	public void setAplication_type_name(String aplication_type_name) {
		Aplication_type_name = aplication_type_name;
	}
	


}
