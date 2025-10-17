package com.dms.model;


import javax.persistence.Transient;

public class CaveatApi {

	
	
	@Transient
	private String Caveat_No;
	
	@Transient
	private String Caveat_Year;
	
	@Transient
	private String message;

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

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "CaveatApi [Caveat_No=" + Caveat_No + ", Caveat_Year=" + Caveat_Year + ", message=" + message + "]";
	}
	
	



}
