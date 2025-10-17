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
@Table(name = "session_tracker_upload")
public class SessionTrackerUpload {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "session_tracker_upload_seq")
	@SequenceGenerator(name = "session_tracker_upload_seq", sequenceName = "session_tracker_upload_seq", allocationSize = 1)
	@Column(name = "stu_id")
	private Long stu_id;
	
	@Column(name = "stu_rcd_mid")
	private Long stu_rcd_mid;
	
	@Column(name = "stu_no_of_pages")
	private Integer stu_no_of_pages;

	@Column(name = "stu_cr_by")
	private Long stu_cr_by;

	@Column(name = "stu_cr_date")
	private Date stu_cr_date;

	@Column(name = "stu_mod_by")
	private Long stu_mod_by;

	@Column(name = "stu_mod_date")
	private Date stu_mod_date;

	

	@Column(name = "stu_stage_lid")
	private Long stu_stage_lid;
	
	@Column(name = "stu_assign_to")
	private Long stu_assign_to;
	
	@Column(name = "stu_rec_status")
	private Integer stu_rec_status;

	

	/*@Column(name = "rcd_accused_status")
	private Integer rcd_accused_status;*/

	@Column(name = "stu_doc_name")
	private String stu_doc_name;



	public Long getStu_id() {
		return stu_id;
	}



	public void setStu_id(Long stu_id) {
		this.stu_id = stu_id;
	}



	public Long getStu_rcd_mid() {
		return stu_rcd_mid;
	}



	public void setStu_rcd_mid(Long stu_rcd_mid) {
		this.stu_rcd_mid = stu_rcd_mid;
	}



	public Integer getStu_no_of_pages() {
		return stu_no_of_pages;
	}



	public void setStu_no_of_pages(Integer stu_no_of_pages) {
		this.stu_no_of_pages = stu_no_of_pages;
	}



	public Long getStu_cr_by() {
		return stu_cr_by;
	}



	public void setStu_cr_by(Long stu_cr_by) {
		this.stu_cr_by = stu_cr_by;
	}



	public Date getStu_cr_date() {
		return stu_cr_date;
	}



	public void setStu_cr_date(Date stu_cr_date) {
		this.stu_cr_date = stu_cr_date;
	}



	public Long getStu_mod_by() {
		return stu_mod_by;
	}



	public void setStu_mod_by(Long stu_mod_by) {
		this.stu_mod_by = stu_mod_by;
	}



	public Date getStu_mod_date() {
		return stu_mod_date;
	}



	public void setStu_mod_date(Date stu_mod_date) {
		this.stu_mod_date = stu_mod_date;
	}



	public Long getStu_stage_lid() {
		return stu_stage_lid;
	}



	public void setStu_stage_lid(Long stu_stage_lid) {
		this.stu_stage_lid = stu_stage_lid;
	}



	public Long getStu_assign_to() {
		return stu_assign_to;
	}



	public void setStu_assign_to(Long stu_assign_to) {
		this.stu_assign_to = stu_assign_to;
	}



	public Integer getStu_rec_status() {
		return stu_rec_status;
	}



	public void setStu_rec_status(Integer stu_rec_status) {
		this.stu_rec_status = stu_rec_status;
	}



	public String getStu_doc_name() {
		return stu_doc_name;
	}



	public void setStu_doc_name(String stu_doc_name) {
		this.stu_doc_name = stu_doc_name;
	}



	@Override
	public String toString() {
		return "SessionTrackerUpload [stu_id=" + stu_id + ", stu_rcd_mid=" + stu_rcd_mid + ", stu_no_of_pages="
				+ stu_no_of_pages + ", stu_cr_by=" + stu_cr_by + ", stu_cr_date=" + stu_cr_date + ", stu_mod_by="
				+ stu_mod_by + ", stu_mod_date=" + stu_mod_date + ", stu_stage_lid=" + stu_stage_lid
				+ ", stu_assign_to=" + stu_assign_to + ", stu_rec_status=" + stu_rec_status + ", stu_doc_name="
				+ stu_doc_name + "]";
	}
	
	
}
