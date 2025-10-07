package com.admin.ihis.dto;

import java.time.LocalDate;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Component;

@Component
public class PlanRequestDto {
	@NotBlank(message = "Plan Name is required")
	@Size(min = 5,  message = "Name must be 5 characters")
	private String planName;
	@NotBlank(message = "description is required")
	@Size(min = 10,  message = "Name must be 10 characters")
	private String  description;
	@NotBlank(message = "planCategory is required")
	@Size(min = 2,  message = "planCategory must be 2 characters")
	private String planCategory;
	@NotBlank(message = "Plan benefit amount is required")
    @Min(value = 100 , message = "Plan benefit amount must be at least 100$")
	private Float planBenefitAmt;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate endDate;
	public PlanRequestDto(String planName, String description, String planCategory, Float planBenefitAmt,
			LocalDate endDate) {
		super();
		this.planName = planName;
		this.description = description;
		this.planCategory = planCategory;
		this.planBenefitAmt = planBenefitAmt;
		this.endDate = endDate;
	}
	public PlanRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getPlanName() {
		return planName;
	}
	public void setPlanName(String planName) {
		this.planName = planName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getPlanCategory() {
		return planCategory;
	}
	public void setPlanCategory(String planCategory) {
		this.planCategory = planCategory;
	}
	public Float getPlanBenefitAmt() {
		return planBenefitAmt;
	}
	public void setPlanBenefitAmt(Float planBenefitAmt) {
		this.planBenefitAmt = planBenefitAmt;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	
}
