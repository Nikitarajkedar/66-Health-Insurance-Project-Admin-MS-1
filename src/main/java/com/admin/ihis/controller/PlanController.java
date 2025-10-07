package com.admin.ihis.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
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

import com.admin.ihis.dto.PlanRequestDto;
import com.admin.ihis.dto.PlanResponceDto;
import com.admin.ihis.service.PlanService;

@RestController
@RequestMapping(value = "/plans")
public class PlanController {

	PlanService planService;

	private static final Logger log = LoggerFactory.getLogger(PlanController.class);

	@Autowired
	public void setPlanService(PlanService planService) {
		this.planService = planService;
	}

	@PostMapping
	public ResponseEntity<PlanResponceDto> addPlan(@RequestBody PlanRequestDto planRequestDto) {
		log.info("Request Receive to add a new Plan:{}", planRequestDto);
		PlanResponceDto planResponceDto = planService.addPlan(planRequestDto);
		log.info("Plan Added succesfully with id :{}", +planResponceDto.getPlanId());
		return new ResponseEntity<PlanResponceDto>(planResponceDto, HttpStatus.CREATED);

	}

	@GetMapping
	public ResponseEntity<List<PlanResponceDto>> getAllPlan() {
		log.info("Request Receive to get Plans:{}");
		List<PlanResponceDto> dbRecord = planService.getAllRecord();
		if (dbRecord != null) {
			log.info("Plans found: {}", dbRecord);
			return new ResponseEntity<List<PlanResponceDto>>(dbRecord, HttpStatus.OK);
		}
		log.warn("Plans not found : {}");
		return new ResponseEntity<List<PlanResponceDto>>(dbRecord, HttpStatus.NO_CONTENT);

	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<PlanResponceDto> getPlan(@PathVariable int id) {
		log.info("Fetching plan with ID: {}", id);
		PlanResponceDto planResponceDto = planService.getPlan(id);
		if (planResponceDto != null) {
			log.info("Plan found: {}", planResponceDto);

			return new ResponseEntity<PlanResponceDto>(planResponceDto, HttpStatus.OK);
		}
		log.warn("Plan not found for ID: {}", id);
		return new ResponseEntity<PlanResponceDto>(planResponceDto, HttpStatus.NO_CONTENT);

	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<PlanResponceDto> updatePlan(@RequestBody PlanRequestDto planRequestDto,
			@PathVariable int id) {
		log.info("Recived request for Updating Plan record with this Id : {} ", id);
		PlanResponceDto planResponceDto = planService.updatePlan(planRequestDto, id);
		if (planRequestDto != null) {
			log.info("Plan is Updatating : {}", planResponceDto);
			return new ResponseEntity<PlanResponceDto>(planResponceDto, HttpStatus.OK);
		}
		log.warn("Plan record is not Found with this Id: {}", id);
		return new ResponseEntity<PlanResponceDto>(planResponceDto, HttpStatus.NO_CONTENT);

	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<String> deletPlan(@PathVariable int id) {
		log.info("Request received to delete plan with ID: {}", id);

		String msg = planService.deletPlan(id);
		if (msg != null) {
			log.info("Plan deleted successfully: {}", msg);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		}
		log.warn("No plan found to delete with ID: {}", id);
		return new ResponseEntity<String>(msg, HttpStatus.NO_CONTENT);
	}

	@PatchMapping(value = "/isActive/{id}")
	public ResponseEntity<String> status(@PathVariable int id, @RequestParam String status) {
		log.info("Received Request to change Status with this ID : {}-> covert to Status:{}", id, status);
		String msg = planService.status(id, status);
		if (msg != null) {
			log.info("Status change :{}" + status);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		}
		log.warn("NO Plan found for change status :{}", id);
		return new ResponseEntity<String>(msg, HttpStatus.NO_CONTENT);

	}

}
