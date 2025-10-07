package com.admin.ihis.service;

import java.util.List;

import com.admin.ihis.dto.CaseWorkerRequestDto;
import com.admin.ihis.entity.CaseWorkerEntity;

public interface CaseWorkerService {


	CaseWorkerEntity addCaseWorker(CaseWorkerEntity caseWorkerEntity);

	CaseWorkerEntity getCaseWorker(int id);

	CaseWorkerEntity updateCaseWorker(int id, CaseWorkerRequestDto caseWorkerRequestDto);

	String softDeletorActive(int id, String isActive);

	String hardDelet(int id);



	List<CaseWorkerEntity> getAllCaseWorker();

	

	
	

}
