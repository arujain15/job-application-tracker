package com.arushi.jobtracker.dto;

import java.time.LocalDate;

import com.arushi.jobtracker.enums.ApplicationStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationResponseDTO {
	private Long id;
	private String companyJobId;
	private String companyName;
	private String jobRole;
	private LocalDate applicationDate;
	private ApplicationStatus applicationStatus;
	private String jobLink;
	private String location;
	private double packageOffered;
	private String notes;
}
