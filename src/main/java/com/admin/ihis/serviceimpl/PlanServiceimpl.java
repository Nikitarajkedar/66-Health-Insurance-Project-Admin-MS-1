package com.admin.ihis.serviceimpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.admin.ihis.dto.PlanRequestDto;
import com.admin.ihis.dto.PlanResponceDto;
import com.admin.ihis.entity.PlanEntity;
import com.admin.ihis.repository.PlanRepository;
import com.admin.ihis.service.PlanService;

@Service
public class PlanServiceimpl implements PlanService {

	PlanRepository planRepository;
	ModelMapper mapper;
	@Autowired
	public void setPlanRepository(PlanRepository planRepository) {
		this.planRepository = planRepository;
	}

	@Autowired
	public void setMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}


	@Override
	public PlanResponceDto addPlan(PlanRequestDto planRequestDto) {
		PlanEntity planEntity=mapper.map(planRequestDto,PlanEntity.class);
		planEntity.setStartDate(LocalDate.now());
		PlanEntity savePlan = planRepository.save(planEntity);		 
		return mapper.map(savePlan,PlanResponceDto.class);
	}

	@Override
	public List<PlanResponceDto> getAllRecord() {
		List<PlanEntity> allPlan = planRepository.findAll();
		List<PlanResponceDto>  listPlanResponceDto=new ArrayList<PlanResponceDto>();
		for(PlanEntity plan: allPlan) {
			if(plan!=null) {
				PlanResponceDto planResponceDto=mapper.map(plan,PlanResponceDto.class);
				listPlanResponceDto.add(planResponceDto);
			}

		}

		return listPlanResponceDto;
	}

	@Override
	public PlanResponceDto getPlan(int id) {

		if(planRepository.existsById(id)) {

			PlanEntity planEntity=planRepository.findById(id).get();
			if(planEntity.getIsActive().equalsIgnoreCase("Active")) {
				return mapper.map(planEntity,	PlanResponceDto.class);
			}

		}
		return null;
	}

	@Override
	public PlanResponceDto updatePlan(PlanRequestDto planRequestDto, int id) {
		if (planRepository.existsById(id)) {
			PlanEntity dbPlan=planRepository.findById(id).get();
			mapper.map(planRequestDto,dbPlan);
			dbPlan.setPlanId(id);
			
			PlanResponceDto planResponceDto=mapper.map(dbPlan, PlanResponceDto.class);
			return planResponceDto;

		}				
		return null;
	}

	@Override
	public String deletPlan(int id) {
		if(planRepository.existsById(id)) {
			planRepository.deleteById(id);
			return "Delet data from DataBase";
		}
		return "Record is not found";
	}

	@Override
	public String status(int id, String status) {
		if(planRepository.existsById(id)) {
			PlanEntity planEntity = planRepository.findById(id).get();
			if(planEntity.getIsActive().equalsIgnoreCase(status)) {

				return "AllReady Available :"+status;

			}
			planEntity.setIsActive(status);
			planEntity.setPlanId(id);
			planRepository.save(planEntity);
			return "Status change :"+status;
		}
		return null;
	}






}
