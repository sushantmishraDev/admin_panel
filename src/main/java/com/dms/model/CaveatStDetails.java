package com.dms.model;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "caveat_st_details")
public class CaveatStDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "caveat_st_deatils_seq")
	@SequenceGenerator(name = "caveat_st_deatils_seq", sequenceName = "caveat_st_deatils_seq", allocationSize = 1)
	@Column(name = "csd_id")
	private Long csd_id;
	
	
	@Column(name = "csd_cav_mid")
	private Long csd_cav_mid;	
	
	@Column(name = "csd_st_number")
	private String csd_st_number;
	
	@Column(name="csd_st_year")
	private Integer csd_st_year;
	
	@Column(name = "csd_judge_name")
	private String csd_judge_name;
	
	@Column(name = "csd_judge_designation")
	private Long csd_judge_designation;
	
	@Column(name="csd_rec_status")
	private Integer csd_rec_status;
	
	@Column(name="csd_order_date")
	private Date csd_order_date;
	
	@Column(name = "csd_case_type")
	private Long csd_case_type;	
	
	@Transient
	private String stOrderDate;
	
	public String getStOrderDate() {
		return stOrderDate;
	}

	public void setStOrderDate(String stOrderDate) {
		this.stOrderDate = stOrderDate;
	}

	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "csd_case_type",insertable = false, updatable = false)
	private LowerCourtCaseType  stLowerCaseType;
	
	
/*	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name = "csd_judge_designation",insertable = false, updatable = false)
	private LowerCourtTypes  judgeDesignation;*/

	public LowerCourtCaseType getStLowerCaseType() {
		return stLowerCaseType;
	}

	public void setStLowerCaseType(LowerCourtCaseType stLowerCaseType) {
		this.stLowerCaseType = stLowerCaseType;
	}

	public Long getCsd_case_type() {
		return csd_case_type;
	}

	public void setCsd_case_type(Long csd_case_type) {
		this.csd_case_type = csd_case_type;
	}

	public Long getCsd_id() {
		return csd_id;
	}

	public void setCsd_id(Long csd_id) {
		this.csd_id = csd_id;
	}

	public Long getCsd_cav_mid() {
		return csd_cav_mid;
	}

	public void setCsd_cav_mid(Long csd_cav_mid) {
		this.csd_cav_mid = csd_cav_mid;
	}

	public String getCsd_st_number() {
		return csd_st_number;
	}

	public void setCsd_st_number(String csd_st_number) {
		this.csd_st_number = csd_st_number;
	}

	public Integer getCsd_st_year() {
		return csd_st_year;
	}

	public void setCsd_st_year(Integer csd_st_year) {
		this.csd_st_year = csd_st_year;
	}

	public String getCsd_judge_name() {
		return csd_judge_name;
	}

	public void setCsd_judge_name(String csd_judge_name) {
		this.csd_judge_name = csd_judge_name;
	}

	public Long getCsd_judge_designation() {
		return csd_judge_designation;
	}

	public void setCsd_judge_designation(Long csd_judge_designation) {
		this.csd_judge_designation = csd_judge_designation;
	}

	public Integer getCsd_rec_status() {
		return csd_rec_status;
	}

	public void setCsd_rec_status(Integer csd_rec_status) {
		this.csd_rec_status = csd_rec_status;
	}

	public Date getCsd_order_date() {
		return csd_order_date;
	}

	public void setCsd_order_date(Date csd_order_date) {
		this.csd_order_date = csd_order_date;
	}	
	
}

