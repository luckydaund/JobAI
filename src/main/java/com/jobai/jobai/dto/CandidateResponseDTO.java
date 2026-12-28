package com.jobai.jobai.dto;

import java.math.BigDecimal;

public class CandidateResponseDTO {

	
	 private Integer candidateId;
	    private Integer userId;
	    private String name;
	    private String email;
	    private String qualification;
	    private BigDecimal experienceYears;
	    private String currentJobTitle;
	    private String skillsSummary;
	    private String linkedinUrl;
	    private String githubUrl;
		public CandidateResponseDTO() {
			super();
		}
		public CandidateResponseDTO(Integer candidateId, Integer userId, String name, String email,
				String qualification, BigDecimal experienceYears, String currentJobTitle, String skillsSummary,
				String linkedinUrl, String githubUrl) {
			super();
			this.candidateId = candidateId;
			this.userId = userId;
			this.name = name;
			this.email = email;
			this.qualification = qualification;
			this.experienceYears = experienceYears;
			this.currentJobTitle = currentJobTitle;
			this.skillsSummary = skillsSummary;
			this.linkedinUrl = linkedinUrl;
			this.githubUrl = githubUrl;
		}
		public Integer getCandidateId() {
			return candidateId;
		}
		public void setCandidateId(Integer candidateId) {
			this.candidateId = candidateId;
		}
		public Integer getUserId() {
			return userId;
		}
		public void setUserId(Integer userId) {
			this.userId = userId;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getQualification() {
			return qualification;
		}
		public void setQualification(String qualification) {
			this.qualification = qualification;
		}
		public BigDecimal getExperienceYears() {
			return experienceYears;
		}
		public void setExperienceYears(BigDecimal experienceYears) {
			this.experienceYears = experienceYears;
		}
		public String getCurrentJobTitle() {
			return currentJobTitle;
		}
		public void setCurrentJobTitle(String currentJobTitle) {
			this.currentJobTitle = currentJobTitle;
		}
		public String getSkillsSummary() {
			return skillsSummary;
		}
		public void setSkillsSummary(String skillsSummary) {
			this.skillsSummary = skillsSummary;
		}
		public String getLinkedinUrl() {
			return linkedinUrl;
		}
		public void setLinkedinUrl(String linkedinUrl) {
			this.linkedinUrl = linkedinUrl;
		}
		public String getGithubUrl() {
			return githubUrl;
		}
		public void setGithubUrl(String githubUrl) {
			this.githubUrl = githubUrl;
		}
	    
}
