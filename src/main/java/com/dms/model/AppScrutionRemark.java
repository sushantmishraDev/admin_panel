package com.dms.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;


@Entity
@Table(name = "app_scrutiny_remarks")
public class AppScrutionRemark {

	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "app_scrution_remark_seq")
	@SequenceGenerator(name = "app_scrution_remark_seq", sequenceName = "app_scrution_remark_seq", allocationSize = 1)
	@Column(name = "asr_id")
	private Long asr_id;
	
	@Column(name = "asr_ap_mid")
	private Long asr_ap_mid;

	@Column(name = "asr_remrk")
	private String asr_remrk;
	
	
	@Column(name = "asr_cr_date")
	private Date asr_cr_date;

	@Column(name = "asr_stage")
	private Long asr_stage;

	public Long getAsr_id() {
		return asr_id;
	}

	public void setAsr_id(Long asr_id) {
		this.asr_id = asr_id;
	}

	public Long getAsr_ap_mid() {
		return asr_ap_mid;
	}

	public void setAsr_ap_mid(Long asr_ap_mid) {
		this.asr_ap_mid = asr_ap_mid;
	}

	public String getAsr_remrk() {
		return asr_remrk;
	}

	public void setAsr_remrk(String asr_remrk) {
		this.asr_remrk = asr_remrk;
	}

	public Date getAsr_cr_date() {
		return asr_cr_date;
	}

	public void setAsr_cr_date(Date asr_cr_date) {
		this.asr_cr_date = asr_cr_date;
	}

	public Long getAsr_stage() {
		return asr_stage;
	}

	public void setAsr_stage(Long asr_stage) {
		this.asr_stage = asr_stage;
	}
	
	
}
