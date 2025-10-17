package com.dms.model;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Where;

@Entity
@Table(name = "registered_case_details")
public class RegisteredCaseDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "registeredcase_seq")
	@SequenceGenerator(name = "registeredcase_seq", sequenceName = "registeredcase_seq", allocationSize = 1)
	@Column(name = "rcd_id")
	private Long rcd_id;
	
	@Column(name = "rcd_specail_category")
	private Long rcd_specail_category;

	@Column(name="rcd_dt_id")
	private Long rcd_dt_id;
	
	@Column(name = "rcd_cr_by")
	private Long rcd_cr_by;

	@Column(name = "rcd_cr_date")
	private Date rcd_cr_date;

	@Column(name = "rcd_mod_by")
	private Long rcd_mod_by;

	@Column(name = "rcd_mod_date")
	private Date rcd_mod_date;

	@Column(name = "rcd_bench_code_lid")
	private Long rcd_bench_code_lid;

	@Column(name = "rcd_stage_lid")
	private Long rcd_stage_lid;
	
	@Column(name = "rcd_assign_to")
	private Long rcd_assign_to;
	
	@Column(name = "rcd_cis_ct_id")
	private Long rcd_cis_ct_id;

	@Column(name = "rcd_sequence")
	private Integer rcd_sequence;
	
	
	@Column(name = "rcd_notice_no")
	private String rcd_notice_no;


	/*@Column(name = "rcd_accused_status")
	private Integer rcd_accused_status;*/

	@Column(name = "rcd_fir_no")
	private String rcd_fir_no;

	@Column(name = "rcd_fir_date")
	private Date rcd_fir_date;

	@Column(name = "rcd_police_station")
	private String rcd_police_station;

	@Column(name = "rcd_sen_award")
	private String rcd_sen_award;

	@Column(name = "rcd_sen_under")
	private String rcd_sen_under;


	@Column(name = "rcd_draft_no")
	private String rcd_draft_no;
	
	@Column(name = "rcd_diary_no")
	private String rcd_diary_no;
	
	@Column(name="rcd_case_year")
	private Integer rcd_case_year;

	@Column(name="rcd_sen_ctz")
    private boolean  rcd_sen_ctz;
	
	@Column(name="rcd_sc_st")
    private	boolean rcd_sc_st;
	
	@Column(name="rcd_wm_ch")
    private boolean  rcd_wm_ch;
	
	@Column(name="rcd_efile_jurisdiction")
	private String rcd_efile_jurisdiction;
	
	@Column(name="rcd_send_to_cis")
	private Boolean rcd_send_to_cis;
	
	
	@Transient
	private String submittedDate;
	
	
	
	
	
	public String getSubmittedDate() {
		return submittedDate;
	}

	public void setSubmittedDate(String submittedDate) {
		this.submittedDate = submittedDate;
	}

	public Boolean getRcd_send_to_cis() {
		return rcd_send_to_cis;
	}

	public void setRcd_send_to_cis(Boolean rcd_send_to_cis) {
		this.rcd_send_to_cis = rcd_send_to_cis;
	}

	public String getRcd_fee() {
		return rcd_fee;
	}

	public void setRcd_fee(String rcd_fee) {
		this.rcd_fee = rcd_fee;
	}

	@Column(name="rcd_dvg")
	private boolean  rcd_dvg;
	
	@Column(name="rcd_lg_ad")
	private boolean  rcd_lg_ad;
	
	@Column(name="rcd_cust")
	private boolean  rcd_cust; 
	
	@Column(name="rcd_ct_id")
	private Long rcd_ct_id;
	
	@Column(name="rcd_case_no")
	private Integer rcd_case_no;
	
	@Column(name = "rcd_remark")
	private String rcd_remark;
	
	@Column(name = "rcd_fee")
	private String rcd_fee;
	
	@Column(name = "rcd_supervisor_stamp")
	private Long rcd_supervisor_stamp;
	
	
	@Column(name="rcd_notice_verify")
	private boolean  rcd_notice_verify; 
	
	

	public boolean isRcd_notice_verify() {
		return rcd_notice_verify;
	}

	public void setRcd_notice_verify(boolean rcd_notice_verify) {
		this.rcd_notice_verify = rcd_notice_verify;
	}

	public String getRcd_notice_no() {
		return rcd_notice_no;
	}

	public void setRcd_notice_no(String rcd_notice_no) {
		this.rcd_notice_no = rcd_notice_no;
	}

	public Long getRcd_cis_ct_id() {
		return rcd_cis_ct_id;
	}

	public void setRcd_cis_ct_id(Long rcd_cis_ct_id) {
		this.rcd_cis_ct_id = rcd_cis_ct_id;
	}

	public String getRcd_efile_jurisdiction() {
		return rcd_efile_jurisdiction;
	}

	public void setRcd_efile_jurisdiction(String rcd_efile_jurisdiction) {
		this.rcd_efile_jurisdiction = rcd_efile_jurisdiction;
	}

	public Long getRcd_supervisor_stamp() {
		return rcd_supervisor_stamp;
	}

	public void setRcd_supervisor_stamp(Long rcd_supervisor_stamp) {
		this.rcd_supervisor_stamp = rcd_supervisor_stamp;
	}

	public String getRcd_remark() {
		return rcd_remark;
	}

	public void setRcd_remark(String rcd_remark) {
		this.rcd_remark = rcd_remark;
	}

	private transient Long rcd_fd_mid;
	
	private transient CaseFileStage caseFileStage;
	
	private transient Long rcd_ap_mid;
	
	public CaseFileStage getCaseFileStage() {
		return caseFileStage;
	}

	public void setCaseFileStage(CaseFileStage caseFileStage) {
		this.caseFileStage = caseFileStage;
	}

	private transient StampReporterData stampReporterData;
	
	private transient CourtFee courtFee;
	
	private transient List<ImpugnedOrder> ioList;
	
	private transient CrimeDetails cd;
	
	
	
	/*@OneToOne
	@JoinColumn(name="rcd_ct_id",referencedColumnName="_id",insertable=false,updatable=false)
	private CaseType caseType;
	*/
	
	
	/*	
	 @OneToMany(cascade=CascadeType.ALL)
	    @JoinColumn(name="rcd_id")*/
	
	private transient PetitionerDetails petitionerDetails; 
	
	private transient List<PetitionerDetails> ptList; 
	
	private transient List<RespondentDetails> rtList;
	
	private transient List<ActDetails> adList;

	/*
	 @OneToMany(cascade=CascadeType.ALL)
	  @JoinColumn(name="rcd_id")*/
	private  transient RespondentDetails  respondentDetails; 
	
	
	private transient List<CheckList> checkList;
	
	
	
	public CourtFee getCourtFee() {
		return courtFee;
	}

	public void setCourtFee(CourtFee courtFee) {
		this.courtFee = courtFee;
	}

	public List<ImpugnedOrder> getIoList() {
		return ioList;
	}

	public void setIoList(List<ImpugnedOrder> ioList) {
		this.ioList = ioList;
	}

	public CrimeDetails getCd() {
		return cd;
	}

	public void setCd(CrimeDetails cd) {
		this.cd = cd;
	}

	public List<PetitionerDetails> getPtList() {
		return ptList;
	}

	public void setPtList(List<PetitionerDetails> ptList) {
		this.ptList = ptList;
	}

	public List<RespondentDetails> getRtList() {
		return rtList;
	}

	public void setRtList(List<RespondentDetails> rtList) {
		this.rtList = rtList;
	}

	public List<ActDetails> getAdList() {
		return adList;
	}

	public void setAdList(List<ActDetails> adList) {
		this.adList = adList;
	}

	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "rcd_stage_lid",insertable = false, updatable = false)
	private Lookup caseStage;
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "rcd_ct_id",insertable = false, updatable = false)
	private CaseType caseType;
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "rcd_cr_by",insertable = false, updatable = false)
	private User userMaster;
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "rcd_assign_to",insertable = false, updatable = false)
	private User currentUser;
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "rcd_dt_id",insertable = false, updatable = false)
	private District district;
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "rcd_supervisor_stamp",insertable = false, updatable = false)
	private User stampSupervisor;
	
	public User getStampSupervisor() {
		return stampSupervisor;
	}

	public void setStampSupervisor(User stampSupervisor) {
		this.stampSupervisor = stampSupervisor;
	}

	public PetitionerDetails getPetitionerDetails() {
		return petitionerDetails;
	}

	public District getDistrict() {
		return district;
	}

	public void setDistrict(District district) {
		this.district = district;
	}

	public void setPetitionerDetails(PetitionerDetails petitionerDetails) {
		this.petitionerDetails = petitionerDetails;
	}

	public RespondentDetails getRespondentDetails() {
		return respondentDetails;
	}

	public void setRespondentDetails(RespondentDetails respondentDetails) {
		this.respondentDetails = respondentDetails;
	}

	public Long getRcd_id() {
		return rcd_id;
	}

	public void setRcd_id(Long rcd_id) {
		this.rcd_id = rcd_id;
	}

	public Long getRcd_specail_category() {
		return rcd_specail_category;
	}

	public void setRcd_specail_category(Long rcd_specail_category) {
		this.rcd_specail_category = rcd_specail_category;
	}


	public Long getRcd_cr_by() {
		return rcd_cr_by;
	}

	public void setRcd_cr_by(Long rcd_cr_by) {
		this.rcd_cr_by = rcd_cr_by;
	}
	
	

	public User getCurrentUser() {
		return currentUser;
	}

	public void setCurrentUser(User currentUser) {
		this.currentUser = currentUser;
	}

	public Date getRcd_cr_date() {
		return rcd_cr_date;
	}

	public void setRcd_cr_date(Date rcd_cr_date) {
		this.rcd_cr_date = rcd_cr_date;
	}

	public Long getRcd_mod_by() {
		return rcd_mod_by;
	}

	public void setRcd_mod_by(Long rcd_mod_by) {
		this.rcd_mod_by = rcd_mod_by;
	}

	public Date getRcd_mod_date() {
		return rcd_mod_date;
	}

	public void setRcd_mod_date(Date rcd_mod_date) {
		this.rcd_mod_date = rcd_mod_date;
	}

	public Long getRcd_bench_code_lid() {
		return rcd_bench_code_lid;
	}

	public void setRcd_bench_code_lid(Long rcd_bench_code_lid) {
		this.rcd_bench_code_lid = rcd_bench_code_lid;
	}

	public Long getRcd_stage_lid() {
		return rcd_stage_lid;
	}

	public void setRcd_stage_lid(Long rcd_stage_lid) {
		this.rcd_stage_lid = rcd_stage_lid;
	}

	public Integer getRcd_sequence() {
		return rcd_sequence;
	}

	public void setRcd_sequence(Integer rcd_sequence) {
		this.rcd_sequence = rcd_sequence;
	}


	public String getRcd_fir_no() {
		return rcd_fir_no;
	}

	public void setRcd_fir_no(String rcd_fir_no) {
		this.rcd_fir_no = rcd_fir_no;
	}

	public Date getRcd_fir_date() {
		return rcd_fir_date;
	}

	public void setRcd_fir_date(Date rcd_fir_date) {
		this.rcd_fir_date = rcd_fir_date;
	}

	public String getRcd_police_station() {
		return rcd_police_station;
	}

	public void setRcd_police_station(String rcd_police_station) {
		this.rcd_police_station = rcd_police_station;
	}

	public String getRcd_sen_award() {
		return rcd_sen_award;
	}

	public void setRcd_sen_award(String rcd_sen_award) {
		this.rcd_sen_award = rcd_sen_award;
	}

	public String getRcd_sen_under() {
		return rcd_sen_under;
	}

	public void setRcd_sen_under(String rcd_sen_under) {
		this.rcd_sen_under = rcd_sen_under;
	}

	public String getRcd_draft_no() {
		return rcd_draft_no;
	}

	public void setRcd_draft_no(String rcd_draft_no) {
		this.rcd_draft_no = rcd_draft_no;
	}


	public Integer getRcd_case_year() {
		return rcd_case_year;
	}

	public void setRcd_case_year(Integer rcd_case_year) {
		this.rcd_case_year = rcd_case_year;
	}

	public boolean isRcd_sen_ctz() {
		return rcd_sen_ctz;
	}

	public void setRcd_sen_ctz(boolean rcd_sen_ctz) {
		this.rcd_sen_ctz = rcd_sen_ctz;
	}

	public boolean isRcd_sc_st() {
		return rcd_sc_st;
	}

	public void setRcd_sc_st(boolean rcd_sc_st) {
		this.rcd_sc_st = rcd_sc_st;
	}

	public boolean isRcd_wm_ch() {
		return rcd_wm_ch;
	}

	public void setRcd_wm_ch(boolean rcd_wm_ch) {
		this.rcd_wm_ch = rcd_wm_ch;
	}

	public boolean isRcd_dvg() {
		return rcd_dvg;
	}

	public void setRcd_dvg(boolean rcd_dvg) {
		this.rcd_dvg = rcd_dvg;
	}
	
	public boolean isRcd_lg_ad() {
		return rcd_lg_ad;
	}

	public void setRcd_lg_ad(boolean rcd_lg_ad) {
		this.rcd_lg_ad = rcd_lg_ad;
	}

	public boolean isRcd_cust() {
		return rcd_cust;
	}

	public void setRcd_cust(boolean rcd_cust) {
		this.rcd_cust = rcd_cust;
	}

	public Long getRcd_dt_id() {
		return rcd_dt_id;
	}

	public void setRcd_dt_id(Long rcd_dt_id) {
		this.rcd_dt_id = rcd_dt_id;
	}

	public Long getRcd_ct_id() {
		return rcd_ct_id;
	}

	public void setRcd_ct_id(Long rcd_ct_id) {
		this.rcd_ct_id = rcd_ct_id;
	}

	public Long getRcd_assign_to() {
		return rcd_assign_to;
	}

	public void setRcd_assign_to(Long rcd_assign_to) {
		this.rcd_assign_to = rcd_assign_to;
	}

	public String getRcd_diary_no() {
		return rcd_diary_no;
	}

	public void setRcd_diary_no(String rcd_diary_no) {
		this.rcd_diary_no = rcd_diary_no;
	}

	public List<CheckList> getCheckList() {
		return checkList;
	}

	public void setCheckList(List<CheckList> checkList) {
		this.checkList = checkList;
	}

	public Lookup getCaseStage() {
		return caseStage;
	}

	public void setCaseStage(Lookup caseStage) {
		this.caseStage = caseStage;
	}

	public CaseType getCaseType() {
		return caseType;
	}

	public void setCaseType(CaseType caseType) {
		this.caseType = caseType;
	}

	public StampReporterData getStampReporterData() {
		return stampReporterData;
	}

	public void setStampReporterData(StampReporterData stampReporterData) {
		this.stampReporterData = stampReporterData;
	}

	public Integer getRcd_case_no() {
		return rcd_case_no;
	}

	public void setRcd_case_no(Integer rcd_case_no) {
		this.rcd_case_no = rcd_case_no;
	}

	public User getUserMaster() {
		return userMaster;
	}

	public void setUserMaster(User userMaster) {
		this.userMaster = userMaster;
	}

	public Long getRcd_fd_mid() {
		return rcd_fd_mid;
	}

	public void setRcd_fd_mid(Long rcd_fd_mid) {
		this.rcd_fd_mid = rcd_fd_mid;
	}

	public Long getRcd_ap_mid() {
		return rcd_ap_mid;
	}

	public void setRcd_ap_mid(Long rcd_ap_mid) {
		this.rcd_ap_mid = rcd_ap_mid;
	}
	
	
}
