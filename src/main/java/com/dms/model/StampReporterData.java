package com.dms.model;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Where;

@Entity
@Table(name = "stamp_reporter_data")
public class StampReporterData {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "stamp_reporter_seq")
	@SequenceGenerator(name = "stamp_reporter_seq", sequenceName = "stamp_reporter_seq", allocationSize = 1)
	@Column(name = "srd_id")
	private Long srd_id;
	
	@Column(name = "srd_application")
	private String srd_application;
	
	@Column(name = "srd_sequence")
	private Integer srd_sequence;
	
	@Transient
	private String intimeDate;
	
	
	
	@Column(name = "srd_rcd_mid")
	private Long srd_rcd_mid;
	
	@Column(name = "srd_app_type1")
	private Long srd_app_type1;
	
	@Column(name = "srd_app_type1_no")
	private Integer srd_app_type1_no;
	
	@Column(name = "srd_app_type1_year")
	private Integer srd_app_type1_year;
	
	@Column(name = "srd_app_type2")
	private Long srd_app_type2;
	
	@Column(name = "srd_app_type2_no")
	private Integer srd_app_type2_no;
	
	@Column(name = "srd_app_type2_year")
	private Integer srd_app_type2_year;
	
	@Column(name = "srd_app_type3")
	private Long srd_app_type3;
	
	
	@Column(name = "srd_app_type3_no")
	private Integer srd_app_type3_no;
	
	@Column(name = "srd_app_type3_year")
	private Integer srd_app_type3_year;
	
	@Column(name = "srd_app_type4")
	private Long srd_app_type4;
	
	@Column(name = "srd_app_type4_no")
	private Integer srd_app_type4_no;
	
	@Column(name = "srd_app_type4_year")
	private Integer srd_app_type4_year;
	
	@Column(name = "srd_app_type5")
	private Long srd_app_type5;
	
	@Column(name = "srd_app_type5_no")
	private Integer srd_app_type5_no;
	
	@Column(name = "srd_app_type5_year")
	private Integer srd_app_type5_year;
	
	@Column(name = "srd_category")
	private String srd_category;
	
	@Column(name = "srd_intime")
	private Date srd_intime;
	
	@Column(name = "srd_cognizable")
	private String srd_cognizable;
	
	@Column(name="srd_cav_year")
	private Integer srd_cav_year;
	
	@Column(name = "srd_bench_code")
	private Long srd_bench_code;

	@Column(name = "srd_cav_no")
	private Integer srd_cav_no;

	@Column(name = "srd_remark")
	private String srd_remark;


	@Column(name = "srd_cr_by")
	private Long srd_cr_by;
	
	@Column(name = "srd_cr_date")
	private Date srd_cr_date;
	
	@Column(name="srd_defective")
	private boolean srd_defective;
	
	@Column(name="srd_intime_remark")
	private String srd_intime_remark;
	
	@Column(name="srd_stamp_suff")
	private String srd_stamp_suff;
	
	@Column(name="srd_paper_filed")
	private String srd_paper_filed;
	
	@Column(name="srd_nonmaintainable")
	private boolean srd_nonmaintainable;
	
	@Column(name ="srd_fd_mid")
	private Long srd_fd_mid;
	
	@Column(name ="srd_ap_mid")
	private Long srd_ap_mid;
	
	@Column(name ="srd_rec_status")
	private Integer srd_rec_status;
	
	@Transient
	private Long defective_case_type;

	private transient List<CaseCheckListMapping> CasecheckList;
	
	private transient List<SubmitBsCheckListMapping> submiteBSmapping;

	private transient Application application;
	
	@Transient
	private List<ApplicationCourtFee> applicationCourtFee;

	@Transient
	private RegistarVerify registarVerify;

	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "srd_cr_by",insertable = false, updatable = false)
	private User userMaster;
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "srd_app_type1",insertable = false, updatable = false)
	private ApplicationTypes applicationType1;
	
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "srd_app_type2",insertable = false, updatable = false)
	private ApplicationTypes applicationType2;
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "srd_app_type3",insertable = false, updatable = false)
	private ApplicationTypes applicationType3;
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "srd_app_type4",insertable = false, updatable = false)
	private ApplicationTypes applicationType4;
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "srd_app_type5",insertable = false, updatable = false)
	private ApplicationTypes applicationType5;
	
	@OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "srd_rcd_mid",insertable = false, updatable = false)
	private RegisteredCaseDetails registerCase;
	
	
	
	
		
	public ApplicationTypes getApplicationType1() {
		return applicationType1;
	}

	public void setApplicationType1(ApplicationTypes applicationType1) {
		this.applicationType1 = applicationType1;
	}

	public ApplicationTypes getApplicationType2() {
		return applicationType2;
	}

	public void setApplicationType2(ApplicationTypes applicationType2) {
		this.applicationType2 = applicationType2;
	}

	public ApplicationTypes getApplicationType3() {
		return applicationType3;
	}

	public void setApplicationType3(ApplicationTypes applicationType3) {
		this.applicationType3 = applicationType3;
	}

	public ApplicationTypes getApplicationType4() {
		return applicationType4;
	}

	public void setApplicationType4(ApplicationTypes applicationType4) {
		this.applicationType4 = applicationType4;
	}

	public ApplicationTypes getApplicationType5() {
		return applicationType5;
	}

	public void setApplicationType5(ApplicationTypes applicationType5) {
		this.applicationType5 = applicationType5;
	}

	public Integer getSrd_app_type1_no() {
		return srd_app_type1_no;
	}

	public void setSrd_app_type1_no(Integer srd_app_type1_no) {
		this.srd_app_type1_no = srd_app_type1_no;
	}

	public Integer getSrd_app_type1_year() {
		return srd_app_type1_year;
	}

	public void setSrd_app_type1_year(Integer srd_app_type1_year) {
		this.srd_app_type1_year = srd_app_type1_year;
	}

	public Integer getSrd_app_type2_no() {
		return srd_app_type2_no;
	}

	public void setSrd_app_type2_no(Integer srd_app_type2_no) {
		this.srd_app_type2_no = srd_app_type2_no;
	}

	public Integer getSrd_app_type2_year() {
		return srd_app_type2_year;
	}

	public void setSrd_app_type2_year(Integer srd_app_type2_year) {
		this.srd_app_type2_year = srd_app_type2_year;
	}

	public Integer getSrd_app_type3_no() {
		return srd_app_type3_no;
	}

	public void setSrd_app_type3_no(Integer srd_app_type3_no) {
		this.srd_app_type3_no = srd_app_type3_no;
	}

	public Integer getSrd_app_type3_year() {
		return srd_app_type3_year;
	}

	public void setSrd_app_type3_year(Integer srd_app_type3_year) {
		this.srd_app_type3_year = srd_app_type3_year;
	}

	public Integer getSrd_app_type4_no() {
		return srd_app_type4_no;
	}

	public void setSrd_app_type4_no(Integer srd_app_type4_no) {
		this.srd_app_type4_no = srd_app_type4_no;
	}

	public Integer getSrd_app_type4_year() {
		return srd_app_type4_year;
	}

	public void setSrd_app_type4_year(Integer srd_app_type4_year) {
		this.srd_app_type4_year = srd_app_type4_year;
	}

	public Integer getSrd_app_type5_no() {
		return srd_app_type5_no;
	}

	public void setSrd_app_type5_no(Integer srd_app_type5_no) {
		this.srd_app_type5_no = srd_app_type5_no;
	}

	public Integer getSrd_app_type5_year() {
		return srd_app_type5_year;
	}

	public void setSrd_app_type5_year(Integer srd_app_type5_year) {
		this.srd_app_type5_year = srd_app_type5_year;
	}

	public Integer getSrd_sequence() {
		return srd_sequence;
	}

	public void setSrd_sequence(Integer srd_sequence) {
		this.srd_sequence = srd_sequence;
	}

	public List<ApplicationCourtFee> getApplicationCourtFee() {
		return applicationCourtFee;
	}

	public void setApplicationCourtFee(List<ApplicationCourtFee> applicationCourtFee) {
		this.applicationCourtFee = applicationCourtFee;
	}

	public RegistarVerify getRegistarVerify() {
		return registarVerify;
	}

	public void setRegistarVerify(RegistarVerify registarVerify) {
		this.registarVerify = registarVerify;
	}

	public Application getApplication() {
		return application;
	}

	public void setApplication(Application application) {
		this.application = application;
	}
	
	

	public String getIntimeDate() {
		return intimeDate;
	}

	public void setIntimeDate(String intimeDate) {
		this.intimeDate = intimeDate;
	}

	public Long getSrd_id() {
		return srd_id;
	}

	public void setSrd_id(Long srd_id) {
		this.srd_id = srd_id;
	}

	public String getSrd_application() {
		return srd_application;
	}

	public void setSrd_application(String srd_application) {
		this.srd_application = srd_application;
	}

	public Long getSrd_app_type1() {
		return srd_app_type1;
	}

	public void setSrd_app_type1(Long srd_app_type1) {
		this.srd_app_type1 = srd_app_type1;
	}

	public Long getSrd_app_type2() {
		return srd_app_type2;
	}

	public void setSrd_app_type2(Long srd_app_type2) {
		this.srd_app_type2 = srd_app_type2;
	}

	public Long getSrd_app_type3() {
		return srd_app_type3;
	}

	public void setSrd_app_type3(Long srd_app_type3) {
		this.srd_app_type3 = srd_app_type3;
	}

	public String getSrd_category() {
		return srd_category;
	}

	public void setSrd_category(String srd_category) {
		this.srd_category = srd_category;
	}

	public Date getSrd_intime() {
		return srd_intime;
	}

	public void setSrd_intime(Date srd_intime) {
		this.srd_intime = srd_intime;
	}

	public String getSrd_cognizable() {
		return srd_cognizable;
	}

	public void setSrd_cognizable(String srd_cognizable) {
		this.srd_cognizable = srd_cognizable;
	}

	public Integer getSrd_cav_year() {
		return srd_cav_year;
	}

	public void setSrd_cav_year(Integer srd_cav_year) {
		this.srd_cav_year = srd_cav_year;
	}

	public Long getSrd_bench_code() {
		return srd_bench_code;
	}

	public void setSrd_bench_code(Long srd_bench_code) {
		this.srd_bench_code = srd_bench_code;
	}

	public Integer getSrd_cav_no() {
		return srd_cav_no;
	}

	public void setSrd_cav_no(Integer srd_cav_no) {
		this.srd_cav_no = srd_cav_no;
	}

	public String getSrd_remark() {
		return srd_remark;
	}

	public void setSrd_remark(String srd_remark) {
		this.srd_remark = srd_remark;
	}

	public Long getSrd_cr_by() {
		return srd_cr_by;
	}

	public void setSrd_cr_by(Long srd_cr_by) {
		this.srd_cr_by = srd_cr_by;
	}

	public Date getSrd_cr_date() {
		return srd_cr_date;
	}

	public void setSrd_cr_date(Date srd_cr_date) {
		this.srd_cr_date = srd_cr_date;
	}

	public Long getSrd_rcd_mid() {
		return srd_rcd_mid;
	}

	public void setSrd_rcd_mid(Long srd_rcd_mid) {
		this.srd_rcd_mid = srd_rcd_mid;
	}

	public Long getSrd_app_type4() {
		return srd_app_type4;
	}

	public void setSrd_app_type4(Long srd_app_type4) {
		this.srd_app_type4 = srd_app_type4;
	}

	public Long getSrd_app_type5() {
		return srd_app_type5;
	}

	public void setSrd_app_type5(Long srd_app_type5) {
		this.srd_app_type5 = srd_app_type5;
	}

	public boolean getSrd_defective() {
		return srd_defective;
	}

	public void setSrd_defective(boolean srd_defective) {
		this.srd_defective = srd_defective;
	}

	public String getSrd_intime_remark() {
		return srd_intime_remark;
	}

	public void setSrd_intime_remark(String srd_intime_remark) {
		this.srd_intime_remark = srd_intime_remark;
	}

	public String getSrd_stamp_suff() {
		return srd_stamp_suff;
	}

	public void setSrd_stamp_suff(String srd_stamp_suff) {
		this.srd_stamp_suff = srd_stamp_suff;
	}

	public String getSrd_paper_filed() {
		return srd_paper_filed;
	}

	public void setSrd_paper_filed(String srd_paper_filed) {
		this.srd_paper_filed = srd_paper_filed;
	}

	public User getUserMaster() {
		return userMaster;
	}

	public void setUserMaster(User userMaster) {
		this.userMaster = userMaster;
	}

	public RegisteredCaseDetails getRegisterCase() {
		return registerCase;
	}

	public void setRegisterCase(RegisteredCaseDetails registerCase) {
		this.registerCase = registerCase;
	}

	public Long getDefective_case_type() {
		return defective_case_type;
	}

	public void setDefective_case_type(Long defective_case_type) {
		this.defective_case_type = defective_case_type;
	}

	public boolean isSrd_nonmaintainable() {
		return srd_nonmaintainable;
	}

	public void setSrd_nonmaintainable(boolean srd_nonmaintainable) {
		this.srd_nonmaintainable = srd_nonmaintainable;
	}

	public Long getSrd_fd_mid() {
		return srd_fd_mid;
	}

	public void setSrd_fd_mid(Long srd_fd_mid) {
		this.srd_fd_mid = srd_fd_mid;
	}

	public Long getSrd_ap_mid() {
		return srd_ap_mid;
	}

	public void setSrd_ap_mid(Long srd_ap_mid) {
		this.srd_ap_mid = srd_ap_mid;
	}

	public Integer getSrd_rec_status() {
		return srd_rec_status;
	}

	public void setSrd_rec_status(Integer srd_rec_status) {
		this.srd_rec_status = srd_rec_status;
	}

	public List<CaseCheckListMapping> getCasecheckList() {
		return CasecheckList;
	}

	public void setCasecheckList(List<CaseCheckListMapping> casecheckList) {
		CasecheckList = casecheckList;
	}

	public List<SubmitBsCheckListMapping> getSubmiteBSmapping() {
		return submiteBSmapping;
	}

	public void setSubmiteBSmapping(List<SubmitBsCheckListMapping> submiteBSmapping) {
		this.submiteBSmapping = submiteBSmapping;
	}

	
	

}