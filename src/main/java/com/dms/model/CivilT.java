package com.dms.model;
import javax.persistence.Column;
import javax.persistence.Entity;

import javax.persistence.Id;

import javax.persistence.Table;


public class CivilT {

	
	private String cino;
	
	
	private String res_name;
	
	
	
	private String pet_name;
	
	
	private String efilno;
	
	
	private Short regcase_type;
	
	
	private Integer reg_no;
	
	
	private Short reg_year;
	
	
	private String case_no;
	
	
	

	private String caseLabel;

	public String getCaseLabel() {
		return caseLabel;
	}
	
	public String getCase_no() {
		return case_no;
	}
	
	

	public Short getRegcase_type() {
		return regcase_type;
	}



	public Integer getReg_no() {
		return reg_no;
	}

	public Short getReg_year() {
		return reg_year;
	}

	public String getEfilno() {
		return efilno;
	}

	public String getCino() {
		return cino;
	}

	public String getRes_name() {
		return res_name;
	}

	public String getPet_name() {
		return pet_name;
	}



	
	
	
	}
