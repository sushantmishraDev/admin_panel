package com.dms.model;

import java.util.Date;

public class Search {
	
	private Long stageId;
	private String diary_no;
	private Date stageDate;
	private Date stageDate1;
	
	private Double month;
	
	private Double year;
	
	private Long case_type_id;
	private String case_no;
	private String username;
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	private Integer case_year;
	private String other_hide;
	private int typeId;
	

	
	public int getTypeId() {
		return typeId;
	}

	public void setTypeId(int typeId) {
		this.typeId = typeId;
	}

	public Long getStageId() {
		return stageId;
	}

	public void setStageId(Long stageId) {
		this.stageId = stageId;
	}

	
	public Double getMonth() {
		return month;
	}

	public void setMonth(Double month) {
		this.month = month;
	}

	public Double getYear() {
		return year;
	}

	public void setYear(Double year) {
		this.year = year;
	}

	public String getDiary_no() {
		return diary_no;
	}

	public void setDiary_no(String diary_no) {
		this.diary_no = diary_no;
	}

	public Date getStageDate() {
		return stageDate;
	}

	public void setStageDate(Date stageDate) {
		this.stageDate = stageDate;
	}

	public Date getStageDate1() {
		return stageDate1;
	}

	public void setStageDate1(Date stageDate1) {
		this.stageDate1 = stageDate1;
	}

	public Long getCase_type_id() {
		return case_type_id;
	}

	public void setCase_type_id(Long case_type_id) {
		this.case_type_id = case_type_id;
	}

	public String getCase_no() {
		return case_no;
	}

	public void setCase_no(String case_no) {
		this.case_no = case_no;
	}

	public Integer getCase_year() {
		return case_year;
	}

	public void setCase_year(Integer case_year) {
		this.case_year = case_year;
	}

	public String getOther_hide() {
		return other_hide;
	}

	public void setOther_hide(String other_hide) {
		this.other_hide = other_hide;
	}

	
	
	
	
}
