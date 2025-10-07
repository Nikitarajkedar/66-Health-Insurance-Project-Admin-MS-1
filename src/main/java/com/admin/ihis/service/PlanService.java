package com.admin.ihis.service;

import java.util.List;

import com.admin.ihis.dto.PlanRequestDto;
import com.admin.ihis.dto.PlanResponceDto;

public interface PlanService {

	PlanResponceDto addPlan(PlanRequestDto planRequestDto);

	List<PlanResponceDto> getAllRecord();

	PlanResponceDto updatePlan(PlanRequestDto planRequestDto, int id);

	PlanResponceDto getPlan(int id);

	String deletPlan(int id);

	String status(int id, String status);

}