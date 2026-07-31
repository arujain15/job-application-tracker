package com.arushi.jobtracker.service;

import java.time.LocalDate;
import java.util.List;

import com.arushi.jobtracker.dto.DashboardStatisticsDTO;
import com.arushi.jobtracker.dto.JobApplicationRequestDTO;
import com.arushi.jobtracker.dto.JobApplicationResponseDTO;
import com.arushi.jobtracker.dto.JobSummaryDTO;
import com.arushi.jobtracker.dto.PageResponse;

public interface JobApplicationService {
	
	public JobApplicationResponseDTO saveJobApplication(JobApplicationRequestDTO job);
	
	public List<JobApplicationResponseDTO> showAllJobs();
	
	public JobApplicationResponseDTO getApplicationById(Long id);
	
	public JobApplicationResponseDTO updateApplicationDetails(Long id, JobApplicationRequestDTO dto);
	
	PageResponse<JobApplicationResponseDTO> getAllJobsWithPagination(int page, int size, String sortBy, String direction);
	
	List<JobApplicationResponseDTO> searchByCompanyName(String companyName);
	
	List<JobApplicationResponseDTO> findByApplicationStatus(String status);
	
	List<JobApplicationResponseDTO> findByLocation(String location);
	
	List<JobApplicationResponseDTO> findByCompanyNameAndApplicationStatus(String companyName,
	        String applicationStatus);
	
	public void deleteApplication(Long id);
	
	List<JobApplicationResponseDTO> findByPackageOfferedGreaterThan(double packageOffered);

	List<JobApplicationResponseDTO> findByCompanyNameStartsWith(String prefix);
	
	List<JobApplicationResponseDTO> findByCompanyNameEndingWith(String suffix);
	
	List<JobApplicationResponseDTO> findByApplicationDateBetween(LocalDate start, LocalDate end);
	
	List<JobApplicationResponseDTO> findTop3ByOrderByPackageOfferedDesc();
	
	JobApplicationResponseDTO findFirstByOrderByApplicationDateDesc();
	
	List<JobApplicationResponseDTO> getAllJobsJPQL();
	
	Long countApplications();
	
	Double avgPackage();

	Double highestPackage();

	Double lowestPackage();
	
	List<JobSummaryDTO> getJobSummary();
	
	List<JobApplicationResponseDTO> getJobsGreaterThanPackage(double salary);
	
	int updateApplicationStatus(Long id, String status);
	
	List<Object[]> countApplicationsByStatus();
	
	void deleteByStatus(String status);
	
	DashboardStatisticsDTO getDashboardStatistics();
}
