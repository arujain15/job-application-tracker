package com.arushi.jobtracker.service;

import java.time.LocalDate;
import java.util.List;

import com.arushi.jobtracker.dto.DashboardStatisticsDTO;
import com.arushi.jobtracker.dto.JobSummaryDTO;
import com.arushi.jobtracker.dto.PageResponse;
import com.arushi.jobtracker.entity.JobApplication;

public interface JobApplicationService {
	
	public JobApplication saveJobApplication(JobApplication job);
	
	public List<JobApplication> showAllJobs();
	
	public JobApplication getApplicationById(Long id);
	
	public JobApplication updateApplicationDetails(Long id, JobApplication updatedJob);
	
	PageResponse<JobApplication> getAllJobsWithPagination(int page, int size, String sortBy, String direction);
	
	List<JobApplication> searchByCompanyName(String companyName);
	
	List<JobApplication> findByApplicationStatus(String status);
	
	List<JobApplication> findByLocation(String location);
	
	List<JobApplication> findByCompanyNameAndApplicationStatus(String companyName,
	        String applicationStatus);
	
	public void deleteApplication(Long id);
	
	List<JobApplication> findByPackageOfferedGreaterThan(double packageOffered);

	List<JobApplication> findByCompanyNameStartsWith(String prefix);
	
	List<JobApplication> findByCompanyNameEndingWith(String suffix);
	
	List<JobApplication> findByApplicationDateBetween(LocalDate start, LocalDate end);
	
	List<JobApplication> findTop3ByOrderByPackageOfferedDesc();
	
	JobApplication findFirstByOrderByApplicationDateDesc();
	
	List<JobApplication> getAllJobsJPQL();
	
	Long countApplications();
	
	Double avgPackage();

	Double highestPackage();

	Double lowestPackage();
	
	List<JobSummaryDTO> getJobSummary();
	
	List<JobApplication> getJobsGreaterThanPackage(double salary);
	
	int updateApplicationStatus(Long id, String status);
	
	List<Object[]> countApplicationsByStatus();
	
	void deleteByStatus(String status);
	
	DashboardStatisticsDTO getDashboardStatistics();
}
