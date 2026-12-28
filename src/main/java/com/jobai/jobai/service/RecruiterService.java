package com.jobai.jobai.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jobai.jobai.dto.RecruiterResponseDTO;
import com.jobai.jobai.entity.Recruiter;
import com.jobai.jobai.repository.RecruiterRepository;

@Service
public class RecruiterService {

	public final RecruiterRepository recruiter;
	
	public RecruiterService(RecruiterRepository recruiter) {
		super();
		this.recruiter = recruiter;
	}


	public List<RecruiterResponseDTO> getAllRecruters()
	{
		List<Recruiter> rec = recruiter.findAll();
		return rec.stream()
				.map(recruiter -> new RecruiterResponseDTO(
						  recruiter.getRecruiterId(),
	                        recruiter.getUser().getUserId(),
	                        recruiter.getUser().getName(),
	                        recruiter.getUser().getEmail(),
	                        recruiter.getCompany().getCompanyId(),
	                        recruiter.getCompany().getCompanyName(),
	                        recruiter.getDesignation()))
				.toList();
	}
}
