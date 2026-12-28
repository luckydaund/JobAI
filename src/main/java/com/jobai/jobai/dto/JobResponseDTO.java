package com.jobai.jobai.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class JobResponseDTO {

	 private Integer jobId;
	    private String title;
	    private String description;
	    private String location;
	    private String jobType;
	    private String experienceRequired;
	    private BigDecimal salaryMin;
	    private BigDecimal salaryMax;
	    private String status;
	    private LocalDate applicationDeadline;

	    private Integer companyId;
	    private String companyName;
	    
	    private Integer recruiterId;
	    private String recruiterName;
		public JobResponseDTO() {
			super();
		}
		public JobResponseDTO(Integer jobId, String title, String description, String location, String jobType,
				String experienceRequired, BigDecimal salaryMin, BigDecimal salaryMax, String status,
				LocalDate applicationDeadline, Integer companyId, String companyName, Integer recruiterId,
				String recruiterName) {
			super();
			this.jobId = jobId;
			this.title = title;
			this.description = description;
			this.location = location;
			this.jobType = jobType;
			this.experienceRequired = experienceRequired;
			this.salaryMin = salaryMin;
			this.salaryMax = salaryMax;
			this.status = status;
			this.applicationDeadline = applicationDeadline;
			this.companyId = companyId;
			this.companyName = companyName;
			this.recruiterId = recruiterId;
			this.recruiterName = recruiterName;
		}
		public Integer getJobId() {
			return jobId;
		}
		public void setJobId(Integer jobId) {
			this.jobId = jobId;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		public String getJobType() {
			return jobType;
		}
		public void setJobType(String jobType) {
			this.jobType = jobType;
		}
		public String getExperienceRequired() {
			return experienceRequired;
		}
		public void setExperienceRequired(String experienceRequired) {
			this.experienceRequired = experienceRequired;
		}
		public BigDecimal getSalaryMin() {
			return salaryMin;
		}
		public void setSalaryMin(BigDecimal salaryMin) {
			this.salaryMin = salaryMin;
		}
		public BigDecimal getSalaryMax() {
			return salaryMax;
		}
		public void setSalaryMax(BigDecimal salaryMax) {
			this.salaryMax = salaryMax;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public LocalDate getApplicationDeadline() {
			return applicationDeadline;
		}
		public void setApplicationDeadline(LocalDate applicationDeadline) {
			this.applicationDeadline = applicationDeadline;
		}
		public Integer getCompanyId() {
			return companyId;
		}
		public void setCompanyId(Integer companyId) {
			this.companyId = companyId;
		}
		public String getCompanyName() {
			return companyName;
		}
		public void setCompanyName(String companyName) {
			this.companyName = companyName;
		}
		public Integer getRecruiterId() {
			return recruiterId;
		}
		public void setRecruiterId(Integer recruiterId) {
			this.recruiterId = recruiterId;
		}
		public String getRecruiterName() {
			return recruiterName;
		}
		public void setRecruiterName(String recruiterName) {
			this.recruiterName = recruiterName;
		}

	    
}
