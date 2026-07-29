package com.arushi.jobtracker.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.arushi.jobtracker.dto.JobSummaryDTO;
import com.arushi.jobtracker.entity.JobApplication;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
	List<JobApplication> findByCompanyNameContainingIgnoreCase(String companyName);
	
	List<JobApplication> findByApplicationStatus(String applicationStatus);
	
	List<JobApplication> findByLocation(String location);
	
	List<JobApplication> findByCompanyNameAndApplicationStatus(String companyName,
	        String applicationStatus);
	
	List<JobApplication> findByPackageOfferedGreaterThan(double packageOffered);
	
	List<JobApplication> findByCompanyNameStartsWith(String prefix);
	
	List<JobApplication> findByCompanyNameEndingWith(String suffix);
	
	List<JobApplication> findByApplicationDateBetween(LocalDate start, LocalDate end);
	
	List<JobApplication> findTop3ByOrderByPackageOfferedDesc();
	
	JobApplication findFirstByOrderByApplicationDateDesc();
	
	@Query("Select  j from JobApplication j")
	List<JobApplication> getAllJobsJPQL();
	
	@Query("SELECT COUNT(j) from JobApplication j")
	Long countApplications();
	
	@Query("Select AVG(j.packageOffered) FROM JobApplication j")
	Double avgPackage();
	
	@Query("SELECT MAX(j.packageOffered) FROM JobApplication j")
	Double highestPackage();
	
	@Query("SELECT MIN(j.packageOffered) from JobApplication j")
	Double lowestPackage();
	
	@Query("SELECT new com.arushi.jobtracker.dto.JobSummaryDTO(j.companyName, j.jobRole, j.applicationStatus) from JobApplication j")
	List<JobSummaryDTO> getJobSummary();
	
	@Query("SELECT j FROM JobApplication j WHERE j.packageOffered > :salary")
	List<JobApplication> getJobsGreaterThanPackage(@Param("salary") double salary);
	
	@Modifying
	@Transactional
	@Query(value="UPDATE JOB_APPLICATION SET APPLICATION_STATUS = :status WHERE ID = :id", nativeQuery = true)
	int updateApplicationStatus(@Param("id") Long id, @Param("status") String status);
	
	@Query(value = """
			SELECT APPLICATION_STATUS, COUNT(*)
			FROM JOB_APPLICATION
			GROUP BY APPLICATION_STATUS
			""", nativeQuery = true)
	List<Object[]> countApplicationsByStatus();
			
	void deleteByApplicationStatus(String applicationStatus);
	
	@Transactional
	@Modifying
	@Query("DELETE FROM JobApplication j WHERE j.applicationStatus = :status")
	int deleteByStatus(@Param("status") String status);
}
