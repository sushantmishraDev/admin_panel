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
@Table(name = "caveat_print_log")
public class CaveatPrintLog {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "caveat_print_log_seq")
	@SequenceGenerator(name = "caveat_print_log_seq", sequenceName = "caveat_print_log_seq", allocationSize = 1)
	@Column(name = "cpl_id")
	private Long cpl_id;
	
	@Column(name = "cpl_cav_mid")
	private Long cpl_cav_mid;
	
	@Column(name = "cpl_um_mid")
	private Long cpl_um_mid;
	
	@Column(name = "cpl_date")
	private Date cpl_date;

	public Long getCpl_id() {
		return cpl_id;
	}

	public void setCpl_id(Long cpl_id) {
		this.cpl_id = cpl_id;
	}

	public Long getCpl_cav_mid() {
		return cpl_cav_mid;
	}

	public void setCpl_cav_mid(Long cpl_cav_mid) {
		this.cpl_cav_mid = cpl_cav_mid;
	}

	public Long getCpl_um_mid() {
		return cpl_um_mid;
	}

	public void setCpl_um_mid(Long cpl_um_mid) {
		this.cpl_um_mid = cpl_um_mid;
	}

	public Date getCpl_date() {
		return cpl_date;
	}

	public void setCpl_date(Date cpl_date) {
		this.cpl_date = cpl_date;
	}
	
	
	

}


