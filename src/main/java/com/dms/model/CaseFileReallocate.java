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
@Table(name = "case_file_reallocate")
public class CaseFileReallocate {

	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "case_file_reallocate_seq")
	@SequenceGenerator(name = "case_file_reallocate_seq", sequenceName = "case_file_reallocate_seq", allocationSize = 1)
	@Column(name = "cfr_id")
	private Long cfr_id;
	
	@Column(name = "cfr_rcd_mid")
	private Long cfr_rcd_mid;

	@Column(name = "cfr_remark")
	private String cfr_remark;
	
	
	@Column(name = "cfr_cr_date")
	private Date cfr_cr_date;

	@Column(name = "cfr_cr_by")
	private Long cfr_cr_by;

	public Long getCfr_id() {
		return cfr_id;
	}

	public void setCfr_id(Long cfr_id) {
		this.cfr_id = cfr_id;
	}

	public Long getCfr_rcd_mid() {
		return cfr_rcd_mid;
	}

	public void setCfr_rcd_mid(Long cfr_rcd_mid) {
		this.cfr_rcd_mid = cfr_rcd_mid;
	}

	public String getCfr_remark() {
		return cfr_remark;
	}

	public void setCfr_remark(String cfr_remark) {
		this.cfr_remark = cfr_remark;
	}

	public Date getCfr_cr_date() {
		return cfr_cr_date;
	}

	public void setCfr_cr_date(Date cfr_cr_date) {
		this.cfr_cr_date = cfr_cr_date;
	}

	public Long getCfr_cr_by() {
		return cfr_cr_by;
	}

	public void setCfr_cr_by(Long cfr_cr_by) {
		this.cfr_cr_by = cfr_cr_by;
	}
	
	
}
