package com.arushi.jobtracker.dto;

public class JobSummaryDTO {
	private String companyName;
	private String jobRole;
	private String applicationStatus;
	
	public JobSummaryDTO() {
	}

	public JobSummaryDTO(String companyName, String jobRole, String applicationStatus) {
		this.companyName = companyName;
		this.jobRole = jobRole;
		this.applicationStatus = applicationStatus;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getJobRole() {
		return jobRole;
	}

	public void setJobRole(String jobRole) {
		this.jobRole = jobRole;
	}

	public String getApplicationStatus() {
		return applicationStatus;
	}

	public void setApplicationStatus(String applicationStatus) {
		this.applicationStatus = applicationStatus;
	}
		
}
