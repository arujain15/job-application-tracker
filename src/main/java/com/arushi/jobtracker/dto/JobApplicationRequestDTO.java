package com.arushi.jobtracker.dto;

import java.time.LocalDate;

import com.arushi.jobtracker.enums.ApplicationStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationRequestDTO {

	@NotBlank(message="Company Job ID is Required")
	private String companyJobId;
	
	@NotBlank(message="Company Name is Required")
	@Size(min = 2, max = 50)
	private String companyName;
	
	@NotBlank(message="Job Role is Required")
	private String jobRole;
	
	@NotNull(message = "Application Date is Required")
	private LocalDate applicationDate;
	
	@NotNull(message = "Application Status is Required")
	private ApplicationStatus applicationStatus;
	
	private String jobLink;
	
	@NotBlank(message = "Location is required")
	private String location;
	
	@Positive(message = "Package Offered must be greater than zero")
	private double packageOffered;
	
	private String notes;
	
	
}

