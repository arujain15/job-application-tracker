package com.arushi.jobtracker.entity;

import java.time.LocalDate;

import org.hibernate.validator.constraints.URL;

import com.arushi.jobtracker.enums.ApplicationStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="job_application")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobApplication {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank(message = "Company Job ID is Required")
	private String companyJobId;
	@NotBlank(message = "Company Name is required")
	@Size(min = 2, max = 50, message = "Company Name must be between 2 and 50 characters")
	private String companyName;
	@NotBlank(message = "Job Role is required")
	private String jobRole;
	@NotNull(message = "Application Date is required")
	private LocalDate applicationDate;
	
	@NotNull(message = "Application Status is required")
	@Enumerated(EnumType.STRING)
	private ApplicationStatus applicationStatus;
	@URL
	private String jobLink;
	@NotBlank(message = "Location is required")
	private String location;
	@Positive(message = "Package Offered must be greater than zero")
	private double packageOffered;
	private String notes;
}
