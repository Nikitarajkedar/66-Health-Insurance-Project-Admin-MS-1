package com.admin.ihis.resource;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.admin.ihis.dto.CaseWorkerRequestDto;
import com.admin.ihis.dto.CaseWorkerResponceDto;
import com.admin.ihis.entity.CaseWorkerEntity;
import com.admin.ihis.service.CaseWorkerService;
@Component
public class CaseWorkerResource {
	CaseWorkerService caseWorkerService;
	ModelMapper mapper;

	public CaseWorkerResource(CaseWorkerService caseWorkerService, ModelMapper mapper) {
		super();
		this.caseWorkerService = caseWorkerService;
		this.mapper = mapper;
	}



	public CaseWorkerResponceDto addCaseWorker(CaseWorkerRequestDto classWorkerRequestDto) {

		CaseWorkerEntity  caseWorkerEntity=mapper.map(classWorkerRequestDto, CaseWorkerEntity.class);

		CaseWorkerEntity dbCaseWorkerEntity=caseWorkerService.addCaseWorker(caseWorkerEntity);

		CaseWorkerResponceDto classWorkerResponceDto=mapper.map(dbCaseWorkerEntity, CaseWorkerResponceDto.class);

		return classWorkerResponceDto;
	}



	public CaseWorkerResponceDto getCaseWorker(int id) {

		CaseWorkerEntity dbcaseWorkerEntity = caseWorkerService.getCaseWorker(id);
		if (dbcaseWorkerEntity!=null) {

			return mapper.map(dbcaseWorkerEntity, CaseWorkerResponceDto.class);

		}
		return null;
	}

	public List<CaseWorkerResponceDto> getAllCaseWorker() {
		List<CaseWorkerEntity> dbListCaseWorker = caseWorkerService.getAllCaseWorker();
		List<CaseWorkerResponceDto> caseWorkerResponceDto=new ArrayList<CaseWorkerResponceDto>();
		for(CaseWorkerEntity caseWorkerEntity:dbListCaseWorker) {
			if(caseWorkerEntity!=null) {
				CaseWorkerResponceDto map = mapper.map(caseWorkerEntity,CaseWorkerResponceDto.class);	
				caseWorkerResponceDto.add(map);
			}

		}
		return caseWorkerResponceDto; 
	}



	public CaseWorkerResponceDto updateCaseWorker(int id, CaseWorkerRequestDto caseWorkerRequestDto) {

		CaseWorkerEntity dbcaseWorker=caseWorkerService.updateCaseWorker(id,caseWorkerRequestDto);
		if(dbcaseWorker!=null)
			return mapper.map(dbcaseWorker, CaseWorkerResponceDto.class);
		return null;
	}



	public String softDeletorActive(int id, String isActive) {


		String msg=caseWorkerService.softDeletorActive(id,isActive);

		if (msg!=null) {
			return msg;
		}

		return msg;
	}




	public String hardDelet(int id) {
		String msg=caseWorkerService.hardDelet(id);

		if (msg!=null) {
			return msg;
		}

		return msg;
	}









}
