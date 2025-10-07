package com.admin.ihis.dto;

import java.time.LocalDate;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class CaseWorkerRequestDto {
	@NotBlank(message = "Name is required")
	@Size(min = 5,  message = "Name must be 5 characters")
	private String csName;
	@NotBlank(message = "Mobile number is required")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Indian mobile number")
	private String mobileNO;
	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	private String emailId;
	@NotNull(message = "Date of Birth is required")
	private LocalDate dateOfBrith;
	@NotBlank(message = "Gender is required")
	@Pattern(regexp = "Male|Female|Other", message = "Gender must be Male, Female or Other")
	private String gender ;
	@NotBlank(message = "SSN is required")
	@Size(min = 9, max = 9, message = "SSN must be 9 characters")
	private String ssn;

	public CaseWorkerRequestDto(String csName, String mobileNO, String emailId, LocalDate dateOfBrith, String gender,
			String ssn) {
		super();
		this.csName = csName;
		this.mobileNO = mobileNO;
		this.emailId = emailId;
		this.dateOfBrith = dateOfBrith;
		this.gender = gender;
		this.ssn = ssn;
	}
	public CaseWorkerRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}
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
	public void setSsn(String userId) {
		this.ssn = userId;
	}


}
