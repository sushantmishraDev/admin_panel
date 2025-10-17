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
@Table(name = "criminal_detail_upload")
public class CriminalDetailUpload {

	
	
	

		@Id
		@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "criminal_detail_upload_seq")
		@SequenceGenerator(name = "criminal_detail_upload_seq", sequenceName = "criminal_detail_upload_seq", allocationSize = 1)
		@Column(name = "cdu_id")
		private Long cdu_id;
		
		@Column(name = "cdu_rcd_mid")
		private Long cdu_rcd_mid;
		
		@Column(name = "cdu_no_of_pages")
		private Integer cdu_no_of_pages;

		@Column(name = "cdu_cr_by")
		private Long cdu_cr_by;

		@Column(name = "cdu_cr_date")
		private Date cdu_cr_date;

		@Column(name = "cdu_mod_by")
		private Long cdu_mod_by;

		@Column(name = "cdu_mod_date")
		private Date cdu_mod_date;

		

		@Column(name = "cdu_stage_lid")
		private Long cdu_stage_lid;
		
		@Column(name = "cdu_assign_to")
		private Long cdu_assign_to;
		
		@Column(name = "cdu_rec_status")
		private Integer cdu_rec_status;

		

		/*@Column(name = "rcd_accused_status")
		private Integer rcd_accused_status;*/

		@Column(name = "cdu_doc_name")
		private String cdu_doc_name;



		public Long getCdu_id() {
			return cdu_id;
		}



		public void setCdu_id(Long cdu_id) {
			this.cdu_id = cdu_id;
		}



		public Long getCdu_rcd_mid() {
			return cdu_rcd_mid;
		}



		public void setCdu_rcd_mid(Long cdu_rcd_mid) {
			this.cdu_rcd_mid = cdu_rcd_mid;
		}



		public Long getCdu_cr_by() {
			return cdu_cr_by;
		}



		public void setCdu_cr_by(Long cdu_cr_by) {
			this.cdu_cr_by = cdu_cr_by;
		}



		public Date getCdu_cr_date() {
			return cdu_cr_date;
		}



		public void setCdu_cr_date(Date cdu_cr_date) {
			this.cdu_cr_date = cdu_cr_date;
		}



		public Long getCdu_mod_by() {
			return cdu_mod_by;
		}



		public void setCdu_mod_by(Long cdu_mod_by) {
			this.cdu_mod_by = cdu_mod_by;
		}



		public Date getCdu_mod_date() {
			return cdu_mod_date;
		}



		public void setCdu_mod_date(Date cdu_mod_date) {
			this.cdu_mod_date = cdu_mod_date;
		}



		public Long getCdu_stage_lid() {
			return cdu_stage_lid;
		}



		public void setCdu_stage_lid(Long cdu_stage_lid) {
			this.cdu_stage_lid = cdu_stage_lid;
		}



		public Long getCdu_assign_to() {
			return cdu_assign_to;
		}



		public void setCdu_assign_to(Long cdu_assign_to) {
			this.cdu_assign_to = cdu_assign_to;
		}



		public Integer getCdu_rec_status() {
			return cdu_rec_status;
		}



		public void setCdu_rec_status(Integer cdu_rec_status) {
			this.cdu_rec_status = cdu_rec_status;
		}



		public String getCdu_doc_name() {
			return cdu_doc_name;
		}



		public void setCdu_doc_name(String cdu_doc_name) {
			this.cdu_doc_name = cdu_doc_name;
		}
		
		



		public Integer getCdu_no_of_pages() {
			return cdu_no_of_pages;
		}



		public void setCdu_no_of_pages(Integer cdu_no_of_pages) {
			this.cdu_no_of_pages = cdu_no_of_pages;
		}



		@Override
		public String toString() {
			return "CriminalDetailUpload [cdu_id=" + cdu_id + ", cdu_rcd_mid=" + cdu_rcd_mid + ", cdu_cr_by="
					+ cdu_cr_by + ", cdu_cr_date=" + cdu_cr_date + ", cdu_mod_by=" + cdu_mod_by + ", cdu_mod_date="
					+ cdu_mod_date + ", cdu_stage_lid=" + cdu_stage_lid + ", cdu_assign_to=" + cdu_assign_to
					+ ", cdu_rec_status=" + cdu_rec_status + ", cdu_doc_name=" + cdu_doc_name + "]";
		}
		
		
		
}
