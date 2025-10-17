package com.dms.model;

public class ReportCount {
	
	private String type =null;
	private Long totalCount = 0l;
	private Long draftCount = 0l;
	private Long dairyCount = 0l;
	private Long repotingCount =0l;
	private Long noGerationCount = 0l;
	private Long moveToDMSCount = 0l;
	private Long defectCount = 0l;
	
	

	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Long getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
	public Long getDraftCount() {
		return draftCount;
	}
	public void setDraftCount(Long draftCount) {
		this.draftCount = draftCount;
	}
	public Long getDairyCount() {
		return dairyCount;
	}
	public void setDairyCount(Long dairyCount) {
		this.dairyCount = dairyCount;
	}
	public Long getRepotingCount() {
		return repotingCount;
	}
	public void setRepotingCount(Long repotingCount) {
		this.repotingCount = repotingCount;
	}
	public Long getNoGerationCount() {
		return noGerationCount;
	}
	public void setNoGerationCount(Long noGerationCount) {
		this.noGerationCount = noGerationCount;
	}
	public Long getMoveToDMSCount() {
		return moveToDMSCount;
	}
	public void setMoveToDMSCount(Long moveToDMSCount) {
		this.moveToDMSCount = moveToDMSCount;
	}
	public Long getDefectCount() {
		return defectCount;
	}
	public void setDefectCount(Long defectCount) {
		this.defectCount = defectCount;
	}
	@Override
	public String toString() {
		return "ReportCount [type=" + type + ", totalCount=" + totalCount + ", draftCount=" + draftCount
				+ ", dairyCount=" + dairyCount + ", repotingCount=" + repotingCount + ", noGerationCount="
				+ noGerationCount + ", moveToDMSCount=" + moveToDMSCount + ", defectCount=" + defectCount + "]";
	}
	
}
