package com.admin.ihis.dto;
import java.time.LocalDate;
import org.springframework.stereotype.Component;
@Component
public class PlanResponceDto {
	private Integer planId;
	private String planName;
	private String  description;
	private String planCategory;
	private Float planBenefitAmt;
	private LocalDate endDate;
	private LocalDate startDate;
	private String isActive="Active";
	public PlanResponceDto(Integer planId, String planName, String description, String planCategory,
			Float planBenefitAmt, LocalDate endDate, LocalDate startDate, String isActive) {
		super();
		this.planId = planId;
		this.planName = planName;
		this.description = description;
		this.planCategory = planCategory;
		this.planBenefitAmt = planBenefitAmt;
		this.endDate = endDate;
		this.startDate = startDate;
		this.isActive = isActive;
	}
	public PlanResponceDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getPlanId() {
		return planId;
	}
	public void setPlanId(Integer planId) {
		this.planId = planId;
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
	
}
