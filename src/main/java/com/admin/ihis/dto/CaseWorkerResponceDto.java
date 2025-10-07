package com.admin.ihis.dto;

import java.time.LocalDate;

public class CaseWorkerResponceDto {
	private String csName;
	private String mobileNO;
	private String emailId;
	private LocalDate dateOfBrith;
	private String gender ;
	private String ssn;
	private String userId;
	private String password;
	private LocalDate startDate;
	private String isActive ;
	public String getCsName() {
		return csName;
	}
	public void setCsName(String csName) {
		this.csName = csName;
	}
	public String getMobileNO() {
		return mobileNO;
	}
	public void setMobileNO(String mobileNO) {
		this.mobileNO = mobileNO;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public LocalDate getDateOfBrith() {
		return dateOfBrith;
	}
	public void setDateOfBrith(LocalDate dateOfBrith) {
		this.dateOfBrith = dateOfBrith;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getSsn() {
		return ssn;
	}
	public void setSsn(String ssn) {
		this.ssn = ssn;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public String getIsActive() {
		return isActive;
	}
	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}
	public CaseWorkerResponceDto(String csName, String mobileNO, String emailId, LocalDate dateOfBrith, String gender,
			String ssn, String userId, String password, LocalDate startDate, String isActive) {
		super();
		this.csName = csName;
		this.mobileNO = mobileNO;
		this.emailId = emailId;
		this.dateOfBrith = dateOfBrith;
		this.gender = gender;
		this.ssn = ssn;
		this.userId = userId;
		this.password = password;
		this.startDate = startDate;
		this.isActive = isActive;
	}
	public CaseWorkerResponceDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
