package com.arushi.jobtracker.service;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.arushi.jobtracker.dto.DashboardStatisticsDTO;
import com.arushi.jobtracker.dto.JobSummaryDTO;
import com.arushi.jobtracker.dto.PageResponse;
import com.arushi.jobtracker.entity.JobApplication;
import com.arushi.jobtracker.exception.JobIdNotFoundException;
import com.arushi.jobtracker.repository.JobApplicationRepository;

@Service
public class JobApplicationServiceImplementation implements JobApplicationService {
	
	private final JobApplicationRepository repo;
	private static final Logger logger =
	        LoggerFactory.getLogger(JobApplicationServiceImplementation.class);
	
	public JobApplicationServiceImplementation(JobApplicationRepository repo) {
	    this.repo = repo;
	}
	
	@Override
	public JobApplication saveJobApplication(JobApplication job) {

	    logger.info("Saving job application for company: {}", job.getCompanyName());

	    JobApplication savedJob = repo.save(job);

	    logger.info("Job application saved successfully with ID: {}", savedJob.getId());

	    return savedJob;
	}

	@Override
	public List<JobApplication> showAllJobs() {
		logger.info("Fetching all job applications");
		
		List<JobApplication> jobs = repo.findAll();
		
		logger.info("Total jobs found: {}", jobs.size());
		return jobs;
	}

	@Override
	public JobApplication getApplicationById(Long id) {
		logger.info("Fetching job with ID: {}", id);
		
		JobApplication jobApplication = repo.findById(id).orElseThrow(() -> new JobIdNotFoundException("Job with ID " + id + " not found."));
		logger.info("Job with ID {} found successfully", id);
		
		return jobApplication;
	}

	@Override
	public JobApplication updateApplicationDetails(Long id, JobApplication updatedJob) {
		
		logger.info("Updating job with ID: {}", id);
		
		JobApplication existingJob = repo.findById(id).orElseThrow(() -> new JobIdNotFoundException("Job with ID " + id + " not found."));
		existingJob.setCompanyName(updatedJob.getCompanyName());
		existingJob.setCompanyJobId(updatedJob.getCompanyJobId());
		existingJob.setJobRole(updatedJob.getJobRole());
		existingJob.setApplicationStatus(updatedJob.getApplicationStatus());
		existingJob.setJobLink(updatedJob.getJobLink());
		existingJob.setApplicationDate(updatedJob.getApplicationDate());
		existingJob.setLocation(updatedJob.getLocation());
		existingJob.setPackageOffered(updatedJob.getPackageOffered());
		existingJob.setNotes(updatedJob.getNotes());
		
		JobApplication updated = repo.save(existingJob);

		logger.info("Job with ID {} updated successfully", id);

		return updated;
	}

	@Override
	public void deleteApplication(Long id) {
		logger.warn("Deleting job with ID: {}", id);
		repo.findById(id).orElseThrow(() -> new JobIdNotFoundException("Job with ID " + id + " not found."));
		repo.deleteById(id);
		logger.info("Job with ID {} deleted successfully", id);
	}

	@Override
	public PageResponse<JobApplication> getAllJobsWithPagination(int page, int size, String sortBy, String direction) {
		
		logger.info(
			    "Fetching page {}, size {}, sortBy {}, direction {}",
			    page,
			    size,
			    sortBy,
			    direction
			);
		
		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		
		Pageable pageable = PageRequest.of(page, size, sort);
		
		Page<JobApplication> pageResult = repo.findAll(pageable);
		return new PageResponse<>(
				pageResult.getContent(),
				pageResult.getNumber(),
				pageResult.getTotalElements(),
				pageResult.getTotalPages(),
				pageResult.getSize(),
				pageResult.isFirst(),
				pageResult.isLast(),
				pageResult.hasNext(),
				pageResult.hasPrevious()); 
	}

	@Override
	public List<JobApplication> searchByCompanyName(String companyName) {
		logger.info("Searching jobs for company: {}", companyName);
		return repo.findByCompanyNameContainingIgnoreCase(companyName);
	}

	@Override
	public List<JobApplication> findByApplicationStatus(String status) {
		
		logger.info("Searching jobs with status: {}", status);
		
		return repo.findByApplicationStatus(status);
	}

	@Override
	public List<JobApplication> findByLocation(String location) {
		
		logger.info("Searching jobs with location: {}", location);
		
		return repo.findByLocation(location);
	}

	@Override
	public List<JobApplication> findByCompanyNameAndApplicationStatus(String companyName, String applicationStatus) {
		
		logger.info("Searching jobs with company name {} and status {}", companyName, applicationStatus);
		
		return repo.findByCompanyNameAndApplicationStatus(companyName, applicationStatus);
	}

	@Override
	public List<JobApplication> findByPackageOfferedGreaterThan(double packageOffered) {
		
		logger.info("Searching jobs with package greater than : {}", packageOffered);
		
		return repo.findByPackageOfferedGreaterThan(packageOffered);
	}

	@Override
	public List<JobApplication> findByCompanyNameStartsWith(String prefix) {
		
		logger.info("Searching jobs with company Name starts with: {}", prefix);
		
		return repo.findByCompanyNameStartsWith(prefix);
	}

	@Override
	public List<JobApplication> findByCompanyNameEndingWith(String suffix) {
		
		logger.info("Searching jobs with company name ending with: {}", suffix);
		
		return repo.findByCompanyNameEndingWith(suffix);
	}

	@Override
	public List<JobApplication> findByApplicationDateBetween(LocalDate start, LocalDate end) {
		
		logger.info("Searching jobs between {} and {}", start, end);
		
		return repo.findByApplicationDateBetween(start, end);
	}

	@Override
	public List<JobApplication> findTop3ByOrderByPackageOfferedDesc() {
		
		logger.info("Fetching top 3 job applications by offered package");
		
		return repo.findTop3ByOrderByPackageOfferedDesc();
	}

	@Override
	public JobApplication findFirstByOrderByApplicationDateDesc() {
		
		logger.info("Fetching latest job application");
		
		return repo.findFirstByOrderByApplicationDateDesc();
	}

	@Override
	public List<JobApplication> getAllJobsJPQL() {
		
		logger.info("Fetching all jobs using JPQL");
		
		return repo.getAllJobsJPQL();
	}

	@Override
	public Long countApplications() {
		return repo.countApplications();
	}

	@Override
	public Double avgPackage() {
		return repo.avgPackage();
	}

	@Override
	public Double highestPackage() {
		return repo.highestPackage();
	}

	@Override
	public Double lowestPackage() {
		return repo.lowestPackage();
	}

	@Override
	public List<JobSummaryDTO> getJobSummary() {
		
		logger.info("Fetching job summary");
		
		return repo.getJobSummary();
	}

	@Override
	public List<JobApplication> getJobsGreaterThanPackage(double salary) {
		
		logger.info("Fetching jobs with package greater than {}", salary);
		
		return repo.getJobsGreaterThanPackage(salary);
	}

	@Override
	public int updateApplicationStatus(Long id, String status) {
		
		logger.info("Updating application status to '{}' for job ID {}",
			    status, id);
		
		return repo.updateApplicationStatus(id, status);
	}

	@Override
	public List<Object[]> countApplicationsByStatus() {
		
		logger.info("Fetching application count grouped by status");
		
		return repo.countApplicationsByStatus();
	}

	@Override
	public void deleteByStatus(String status) {
		
		logger.warn("Deleting all applications having status '{}'", status);
		
		repo.deleteByApplicationStatus(status);
	}

	@Override
	public DashboardStatisticsDTO getDashboardStatistics() {
		
		logger.info("Fetching dashboard statistics");
		
		return new DashboardStatisticsDTO(
				repo.countApplications(),
				repo.avgPackage(),
				repo.highestPackage(),
				repo.lowestPackage());
	}

}
