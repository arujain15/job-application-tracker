package com.arushi.jobtracker.dto;

import com.arushi.jobtracker.enums.ApplicationStatus;

public class JobSummaryDTO {
	private String companyName;
	private String jobRole;
	private ApplicationStatus applicationStatus;
	
	public JobSummaryDTO() {
	}

	public JobSummaryDTO(String companyName, String jobRole, ApplicationStatus applicationStatus) {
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

	public ApplicationStatus getApplicationStatus() {
		return applicationStatus;
	}

	public void setApplicationStatus(ApplicationStatus applicationStatus) {
		this.applicationStatus = applicationStatus;
	}
		
}
