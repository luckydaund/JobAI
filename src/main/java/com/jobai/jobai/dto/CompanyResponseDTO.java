package com.jobai.jobai.dto;

public class CompanyResponseDTO {

	 private Integer companyId;
	 private String companyName;
	 private String description;
	    private String website;
	    private String industry;
	    private String location;
	    private String companySize;
	    private String logoUrl;
		public CompanyResponseDTO() {
			super();
		}
		public CompanyResponseDTO(Integer companyId, String companyName, String description, String website,
				String industry, String location, String companySize, String logoUrl) {
			super();
			this.companyId = companyId;
			this.companyName = companyName;
			this.description = description;
			this.website = website;
			this.industry = industry;
			this.location = location;
			this.companySize = companySize;
			this.logoUrl = logoUrl;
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
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public String getWebsite() {
			return website;
		}
		public void setWebsite(String website) {
			this.website = website;
		}
		public String getIndustry() {
			return industry;
		}
		public void setIndustry(String industry) {
			this.industry = industry;
		}
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		public String getCompanySize() {
			return companySize;
		}
		public void setCompanySize(String companySize) {
			this.companySize = companySize;
		}
		public String getLogoUrl() {
			return logoUrl;
		}
		public void setLogoUrl(String logoUrl) {
			this.logoUrl = logoUrl;
		}
	    
}
