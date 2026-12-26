package com.jobai.jobai.controller;

import com.jobai.jobai.service.ApplicationService;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobai.jobai.dto.CompanyResponseDTO;
import com.jobai.jobai.entity.Company;
import com.jobai.jobai.service.CompanyService;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

	private final ApplicationService applicationService;
	private final CompanyService service;

	public CompanyController(CompanyService service, ApplicationService applicationService) {
		super();
		this.service = service;
		this.applicationService = applicationService;
	}
	
	@GetMapping
	public List<CompanyResponseDTO> getAllCompanies()
	{
		return service.getAllCompnies();
	}
	
}
