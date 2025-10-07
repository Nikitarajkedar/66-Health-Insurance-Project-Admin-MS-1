package com.admin.ihis.controller;

import java.util.List;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.admin.ihis.dto.CaseWorkerRequestDto;
import com.admin.ihis.dto.CaseWorkerResponceDto;
import com.admin.ihis.resource.CaseWorkerResource;


@RestController
@RequestMapping(value = "/caseWorkers")
public class CaseWorkerController {

	CaseWorkerResource caseWorkerResource;
	
	private static final Logger log = LoggerFactory.getLogger(CaseWorkerController.class);

	public CaseWorkerController(CaseWorkerResource caseWorkerResource) {
		super();
		this.caseWorkerResource = caseWorkerResource;
	}

	@PostMapping
	public ResponseEntity<CaseWorkerResponceDto> addCaseWorker(
			@Valid @RequestBody CaseWorkerRequestDto caseWorkerRequestDto) {
		log.info("Request Receive to add new Case Worker : {}",caseWorkerRequestDto);
		CaseWorkerResponceDto dbCaseWorkerResponce = caseWorkerResource.addCaseWorker(caseWorkerRequestDto);
		 log.info("Case Worker added Succesfully with userId :{}",dbCaseWorkerResponce.getUserId());
		return new ResponseEntity<CaseWorkerResponceDto>(dbCaseWorkerResponce, HttpStatus.CREATED);

	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<CaseWorkerResponceDto> getCaseWorker(@PathVariable int id) {
		 log.info("Request Receive to get a new Case Worker:{}");

		CaseWorkerResponceDto dbRecord = caseWorkerResource.getCaseWorker(id);
		if (dbRecord != null) {
			 log.info("caseWorker found: {}", dbRecord);
			return new ResponseEntity<CaseWorkerResponceDto>(dbRecord, HttpStatus.OK);
		}
		 log.warn("Case Worker not found for ID: {}", id);
		return new ResponseEntity<CaseWorkerResponceDto>(dbRecord, HttpStatus.NO_CONTENT);
	}

	@GetMapping(value = "/allCaseWorker")
	public ResponseEntity<List<CaseWorkerResponceDto>> getAllCaseWorker() {
		 log.info("Request Receive to get Case Workers:{}");
		List<CaseWorkerResponceDto> dbRecord = caseWorkerResource.getAllCaseWorker();
		if (dbRecord != null) {
			log.info(" Case Workers found: {}", dbRecord);
			return new ResponseEntity<List<CaseWorkerResponceDto>>(dbRecord, HttpStatus.OK);
		}
		log.warn("Case Workers not found : {}");
		return new ResponseEntity<List<CaseWorkerResponceDto>>(dbRecord, HttpStatus.NO_CONTENT);
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<CaseWorkerResponceDto> updateCaseWorker(@PathVariable int id,
			@RequestBody CaseWorkerRequestDto caseWorkerRequestDto) {
		log.info("tecived request for Updating Case Worker record with this Id : {} ",id);
		CaseWorkerResponceDto dbCaseWorkerResponce = caseWorkerResource.updateCaseWorker(id, caseWorkerRequestDto);
		if (dbCaseWorkerResponce != null) {
			log.info("Case Worker record is Updatating :{}",dbCaseWorkerResponce);
			return new ResponseEntity<CaseWorkerResponceDto>(dbCaseWorkerResponce, HttpStatus.OK);
		}
		 log.warn("Case Worker recoed is not Found with this Id: {}",id);
			return new ResponseEntity<CaseWorkerResponceDto>(dbCaseWorkerResponce, HttpStatus.NO_CONTENT);
	}

	@PatchMapping(value = "isActive/{id}")
	public ResponseEntity<String> isActive(@PathVariable int id,
			@RequestParam(defaultValue = "Active") String isActive) {
		 log.info("Received Request to change Status with this ID : {}-> covert to Status:{}",id,isActive);
		String msg = caseWorkerResource.softDeletorActive(id, isActive);
		if (msg != null) {
			 log.info("Status change :{}"+isActive);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		}
		 log.warn("NO Case Worker record found for change status :{}" ,id);
		return new ResponseEntity<String>(msg, HttpStatus.BAD_REQUEST);
	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<String> hardDelet(@PathVariable int id) {
		 log.info("Request received to delete  Case Worker record with ID: {}", id);
		String msg = caseWorkerResource.hardDelet(id);
		if (msg != null) {
			 log.info(" Case Worker record deleted successfully: {}", msg);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		}
		 log.warn("No Case Worker record found to delete with ID: {}", id);
		return new ResponseEntity<String>(msg, HttpStatus.BAD_REQUEST);

	}

}
