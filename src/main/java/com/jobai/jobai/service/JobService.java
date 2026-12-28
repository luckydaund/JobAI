package com.jobai.jobai.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jobai.jobai.dto.JobResponseDTO;
import com.jobai.jobai.entity.Job;
import com.jobai.jobai.repository.JobRepository;

@Service
public class JobService {

	public final JobRepository jobRepository;

	public JobService(JobRepository jobRepository) {
		super();
		this.jobRepository = jobRepository;
	}
	
	public List<JobResponseDTO> getAllJobs()
	{
		List<Job>jobs =  jobRepository.findAll();
		
		return jobs.stream()
				.map(job -> new JobResponseDTO(
						 job.getJobId(),
	                        job.getTitle(),
	                        job.getDescription(),
	                        job.getLocation(),
	                        job.getJobType(),
	                        job.getExperienceRequired(),
	                        job.getSalaryMin(),
	                        job.getSalaryMax(),
	                        job.getStatus(),
	                        job.getApplicationDeadline(),
	                        job.getCompany().getCompanyId(),
	                        job.getCompany().getCompanyName(),
	                        job.getRecruiter().getRecruiterId(),
	                        job.getRecruiter().getUser().getName()))
				.toList();
		
	}
}
