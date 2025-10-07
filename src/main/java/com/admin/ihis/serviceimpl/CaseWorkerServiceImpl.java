
package com.admin.ihis.serviceimpl;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.admin.ihis.dto.CaseWorkerRequestDto;
import com.admin.ihis.entity.CaseWorkerEntity;
import com.admin.ihis.repository.CaseWorkerRepository;
import com.admin.ihis.service.CaseWorkerService;

@Service
public class CaseWorkerServiceImpl implements CaseWorkerService{
	CaseWorkerRepository caseWorkerRepository;
	ModelMapper mapper;


	public ModelMapper getMapper() {
		return mapper;
	}

	@Autowired
	public void setMapper(ModelMapper mapper) {
		this.mapper = mapper;
	}


	@Autowired
	public void setCaseWorkerRepository(CaseWorkerRepository caseWorkerRepository) {
		this.caseWorkerRepository = caseWorkerRepository;
	}


	@Override
	public CaseWorkerEntity addCaseWorker(CaseWorkerEntity caseWorkerEntity) {

		caseWorkerEntity.setUserId("CW"+System.currentTimeMillis());
		caseWorkerEntity.setPassword(UUID.randomUUID().toString().substring(0,8));
		caseWorkerEntity.setStartDate(LocalDate.now());
		return caseWorkerRepository.save(caseWorkerEntity);
	}


	@Override
	public CaseWorkerEntity getCaseWorker(int id) {

		if(caseWorkerRepository.existsById(id)) {
			CaseWorkerEntity caseWorkerEntity = caseWorkerRepository.findById(id).get();
			if(	caseWorkerEntity.getIsActive().equalsIgnoreCase("Active"))
				return caseWorkerRepository.findById(id).get();

		}
		return null;
	}

	@Override
	public List<CaseWorkerEntity> getAllCaseWorker() {

		return caseWorkerRepository.findAll();
	}


	@Override
	public CaseWorkerEntity updateCaseWorker(int id, CaseWorkerRequestDto caseWorkerRequestDto) {
		if (caseWorkerRepository.existsById(id)) {
			CaseWorkerEntity dbCaseWorker=caseWorkerRepository.findById(id).get();
			mapper.map(caseWorkerRequestDto,dbCaseWorker);
			dbCaseWorker.setCsId(id);
			return caseWorkerRepository.save(dbCaseWorker);

		}		
		return null;
	}


	@Override
	public String softDeletorActive(int id ,String isActive) {

		if(caseWorkerRepository.existsById(id)){

			CaseWorkerEntity dbCaseWorker=caseWorkerRepository.findById(id).get();

			if(dbCaseWorker.getIsActive().equalsIgnoreCase(isActive)) {
				return  "Already  "+isActive;
			}

			dbCaseWorker.setIsActive(isActive);
			dbCaseWorker.setCsId(id);
			caseWorkerRepository.save(dbCaseWorker);
			return "Record is :"+ isActive;
		}
		return "Record is not found";
	}





	@Override
	public String hardDelet(int id) {
		if(caseWorkerRepository.existsById(id)){

			caseWorkerRepository.deleteById(id);

			return "Delet data from DataBase";
		}
		return "Record is not found";
	}










}
