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
import com.arushi.jobtracker.dto.JobApplicationRequestDTO;
import com.arushi.jobtracker.dto.JobApplicationResponseDTO;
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
	
	private JobApplicationResponseDTO mapToResponse(JobApplication job) {
	    return new JobApplicationResponseDTO(
	            job.getId(),
	            job.getCompanyJobId(),
	            job.getCompanyName(),
	            job.getJobRole(),
	            job.getApplicationDate(),
	            job.getApplicationStatus(),
	            job.getJobLink(),
	            job.getLocation(),
	            job.getPackageOffered(),
	            job.getNotes()
	    );
	}
	
	public JobApplicationServiceImplementation(JobApplicationRepository repo) {
	    this.repo = repo;
	}
	
	@Override
	public JobApplicationResponseDTO saveJobApplication(JobApplicationRequestDTO job) {

	    logger.info("Saving job application for company: {}", job.getCompanyName());

	    JobApplication entity = new JobApplication();

	    entity.setCompanyJobId(job.getCompanyJobId());
	    entity.setCompanyName(job.getCompanyName());
	    entity.setJobRole(job.getJobRole());
	    entity.setApplicationDate(job.getApplicationDate());
	    entity.setApplicationStatus(job.getApplicationStatus());
	    entity.setJobLink(job.getJobLink());
	    entity.setLocation(job.getLocation());
	    entity.setPackageOffered(job.getPackageOffered());
	    entity.setNotes(job.getNotes());

	    JobApplication savedJob = repo.save(entity);

	    logger.info("Job application saved successfully with ID: {}", savedJob.getId());

	    return mapToResponse(savedJob);
	}

	@Override
	public List<JobApplicationResponseDTO> showAllJobs() {
		logger.info("Fetching all job applications");
		
		List<JobApplication> jobs = repo.findAll();
		
		logger.info("Total jobs found: {}", jobs.size());
		return jobs.stream()
				.map(this::mapToResponse)
				.toList();
	}

	@Override
	public JobApplicationResponseDTO getApplicationById(Long id) {
		logger.info("Fetching job with ID: {}", id);
		
		JobApplication job = repo.findById(id).orElseThrow(() -> new JobIdNotFoundException("Job with ID " + id + " not found."));
		logger.info("Job with ID {} found successfully", id);
		
		return mapToResponse(job);
	}

	@Override
	public JobApplicationResponseDTO updateApplicationDetails(Long id, JobApplicationRequestDTO dto) {
		
		logger.info("Updating job with ID: {}", id);
		
		JobApplication existingJob = repo.findById(id).orElseThrow(() -> new JobIdNotFoundException("Job with ID " + id + " not found."));
		existingJob.setCompanyName(dto.getCompanyName());
		existingJob.setCompanyJobId(dto.getCompanyJobId());
		existingJob.setJobRole(dto.getJobRole());
		existingJob.setApplicationStatus(dto.getApplicationStatus());
		existingJob.setJobLink(dto.getJobLink());
		existingJob.setApplicationDate(dto.getApplicationDate());
		existingJob.setLocation(dto.getLocation());
		existingJob.setPackageOffered(dto.getPackageOffered());
		existingJob.setNotes(dto.getNotes());
		
		JobApplication updated = repo.save(existingJob);

		logger.info("Job with ID {} updated successfully", id);

		return mapToResponse(updated);
	}

	@Override
	public void deleteApplication(Long id) {
		logger.warn("Deleting job with ID: {}", id);
		repo.findById(id).orElseThrow(() -> new JobIdNotFoundException("Job with ID " + id + " not found."));
		repo.deleteById(id);
		logger.info("Job with ID {} deleted successfully", id);
	}

	@Override
	public PageResponse<JobApplicationResponseDTO> getAllJobsWithPagination(int page, int size, String sortBy, String direction) {
		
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
		
		List<JobApplicationResponseDTO> jobs = pageResult.getContent()
		        .stream()
		        .map(this::mapToResponse)
		        .toList();
		
		return new PageResponse<>(
		        jobs,
		        pageResult.getNumber(),
		        pageResult.getTotalElements(),
		        pageResult.getTotalPages(),
		        pageResult.getSize(),
		        pageResult.isFirst(),
		        pageResult.isLast(),
		        pageResult.hasNext(),
		        pageResult.hasPrevious()
		);
	}

	@Override
	public List<JobApplicationResponseDTO> searchByCompanyName(String companyName) {
		logger.info("Searching jobs for company: {}", companyName);
		List<JobApplication> jobs = repo.findByCompanyNameContainingIgnoreCase(companyName);
		
		return jobs.stream()
				.map(this::mapToResponse)
				.toList();
	}

	@Override
	public List<JobApplicationResponseDTO> findByApplicationStatus(String status) {
		
		logger.info("Searching jobs with status: {}", status);
		
		List<JobApplication> jobs = repo.findByApplicationStatus(status);
		
		return jobs.stream()
				.map(this::mapToResponse)
				.toList();
	}

	@Override
	public List<JobApplicationResponseDTO> findByLocation(String location) {
		
		logger.info("Searching jobs with location: {}", location);
		
		List<JobApplication> jobs = repo.findByLocation(location);
		
		return jobs.stream()
				.map(this::mapToResponse)
				.toList();
	}

	@Override
	public List<JobApplicationResponseDTO> findByCompanyNameAndApplicationStatus(String companyName, String applicationStatus) {
		
		logger.info("Searching jobs with company name {} and status {}", companyName, applicationStatus);
		
		List<JobApplication> jobs = repo.findByCompanyNameAndApplicationStatus(companyName, applicationStatus);
		
		return jobs.stream()
				.map(this::mapToResponse)
				.toList();
	}

	@Override
	public List<JobApplicationResponseDTO> findByPackageOfferedGreaterThan(double packageOffered) {
		
		logger.info("Searching jobs with package greater than : {}", packageOffered);
		
		List<JobApplication> jobs = repo.findByPackageOfferedGreaterThan(packageOffered);
		
		return jobs.stream()
				.map(this::mapToResponse)
				.toList();
	}

	@Override
	public List<JobApplicationResponseDTO> findByCompanyNameStartsWith(String prefix) {
		
		logger.info("Searching jobs with company Name starts with: {}", prefix);
		
		List<JobApplication> jobs = repo.findByCompanyNameStartsWith(prefix);
		
		return jobs.stream()
				.map(this::mapToResponse)
				.toList();
	}

	@Override
	public List<JobApplicationResponseDTO> findByCompanyNameEndingWith(String suffix) {
		
		logger.info("Searching jobs with company name ending with: {}", suffix);
		
		 List<JobApplication> jobs = repo.findByCompanyNameEndingWith(suffix);
		 
		 return jobs.stream()
					.map(this::mapToResponse)
					.toList();
	}

	@Override
	public List<JobApplicationResponseDTO> findByApplicationDateBetween(LocalDate start, LocalDate end) {
		
		logger.info("Searching jobs between {} and {}", start, end);
		
		 List<JobApplication> jobs = repo.findByApplicationDateBetween(start, end);
		 
		 return jobs.stream()
					.map(this::mapToResponse)
					.toList();
	}

	@Override
	public List<JobApplicationResponseDTO> findTop3ByOrderByPackageOfferedDesc() {
		
		logger.info("Fetching top 3 job applications by offered package");
		
		List<JobApplication> jobs = repo.findTop3ByOrderByPackageOfferedDesc();
		
		return jobs.stream()
				.map(this::mapToResponse)
				.toList();
	}

	@Override
	public JobApplicationResponseDTO findFirstByOrderByApplicationDateDesc() {
		
		logger.info("Fetching latest job application");
		
		JobApplication jobs = repo.findFirstByOrderByApplicationDateDesc();
		
		return mapToResponse(jobs);
	}

	@Override
	public List<JobApplicationResponseDTO> getAllJobsJPQL() {
		
		logger.info("Fetching all jobs using JPQL");
		
		List<JobApplication> jobs = repo.getAllJobsJPQL();
		
		return jobs.stream()
				.map(this::mapToResponse)
				.toList();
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
	public List<JobApplicationResponseDTO> getJobsGreaterThanPackage(double salary) {
		
		logger.info("Fetching jobs with package greater than {}", salary);
		
		List<JobApplication> jobs = repo.getJobsGreaterThanPackage(salary);
		
		return jobs.stream()
				.map(this::mapToResponse)
				.toList();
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
				repo.avgPackage() != null
		        ? Math.round(repo.avgPackage() * 100.0) / 100.0
		        : 0.0,
				repo.highestPackage(),
				repo.lowestPackage());
	}

}
