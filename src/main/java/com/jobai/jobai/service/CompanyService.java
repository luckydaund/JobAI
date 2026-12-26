package com.jobai.jobai.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.jobai.jobai.dto.CompanyResponseDTO;
import com.jobai.jobai.entity.Company;
import com.jobai.jobai.repository.CompanyRepository;

@Service
public class CompanyService {

	public final CompanyRepository company;

	public CompanyService(CompanyRepository company) {
		super();
		this.company = company;
	}
	
	public List<CompanyResponseDTO> getAllCompnies()
	{
		List<Company> companyservice =  company.findAll();
		return companyservice.stream()
				.map(company -> new CompanyResponseDTO(
						  company.getCompanyId(),
						  company.getCompanyName(),
						  company.getDescription(),
						  company.getWebsite(),
						  company.getIndustry(),
						  company.getLocation(),
						  company.getCompanySize(),
						  company.getLogoUrl()))
				.toList();
	}
	 
	
	
}
