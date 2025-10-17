package com.dms.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;


@Entity
@Table(name = "change_case_log")
public class CaseTypeChangeLog {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "change_case_log_seq")
	@SequenceGenerator(name = "change_case_log_seq", sequenceName = "change_case_log_seq", allocationSize = 1)
	@Column(name = "ccl_id")
	private Long ccl_id;
	
	@Column(name = "ccl_old_type")
	private Long ccl_old_type;
	
	@Column(name = "ccl_rcd_mid")
	private Long ccl_rcd_mid;
	
	public Long getCcl_rcd_mid() {
		return ccl_rcd_mid;
	}



	public void setCcl_rcd_mid(Long ccl_rcd_mid) {
		this.ccl_rcd_mid = ccl_rcd_mid;
	}



	@Column(name = "ccl_new_type")
	private Long ccl_new_type;
	
	

	@Column(name = "ccl_change_by")
	private Long ccl_change_by;



	public Long getCcl_id() {
		return ccl_id;
	}



	public void setCcl_id(Long ccl_id) {
		this.ccl_id = ccl_id;
	}



	public Long getCcl_old_type() {
		return ccl_old_type;
	}



	public void setCcl_old_type(Long ccl_old_type) {
		this.ccl_old_type = ccl_old_type;
	}



	public Long getCcl_new_type() {
		return ccl_new_type;
	}



	public void setCcl_new_type(Long ccl_new_type) {
		this.ccl_new_type = ccl_new_type;
	}



	public Long getCcl_change_by() {
		return ccl_change_by;
	}



	public void setCcl_change_by(Long ccl_change_by) {
		this.ccl_change_by = ccl_change_by;
	}
	
	
	
	
	
	
}
