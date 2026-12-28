package com.jobai.jobai.dto;

public class RecruiterResponseDTO {

	private Integer recruiterId;
    private Integer userId;
    private String name;
    private String email;
    private Integer companyId;
    private String companyName;
    private String designation;
	public RecruiterResponseDTO() {
		super();
	}
	public RecruiterResponseDTO(Integer recruiterId, Integer userId, String name, String email, Integer companyId,
			String companyName, String designation) {
		super();
		this.recruiterId = recruiterId;
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.companyId = companyId;
		this.companyName = companyName;
		this.designation = designation;
	}
	public Integer getRecruiterId() {
		return recruiterId;
	}
	public void setRecruiterId(Integer recruiterId) {
		this.recruiterId = recruiterId;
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
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
    
}
