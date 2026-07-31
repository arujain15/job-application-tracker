package com.arushi.jobtracker.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.arushi.jobtracker.dto.ApiResponseDTO;
import com.arushi.jobtracker.dto.DashboardStatisticsDTO;
import com.arushi.jobtracker.dto.JobApplicationRequestDTO;
import com.arushi.jobtracker.dto.JobApplicationResponseDTO;
import com.arushi.jobtracker.dto.PageResponse;
import com.arushi.jobtracker.service.JobApplicationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/jobs")
@Tag(
	    name = "Job Application APIs",
	    description = "REST APIs for managing job applications"
	)
public class JobApplicationController {
	private final JobApplicationService service;

	public JobApplicationController(JobApplicationService service) {
		this.service = service;
	}
	
	@Operation(
		    summary = "Add New Job",
		    description = "Creates a new Job Application in the database."
		)
		@ApiResponses({
		    @ApiResponse(responseCode = "201", description = "Job created successfully"),
		    @ApiResponse(responseCode = "400", description = "Validation failed")
		})
	@PostMapping
	public ResponseEntity<ApiResponseDTO<JobApplicationResponseDTO>> addJob(
	        @Valid @RequestBody JobApplicationRequestDTO dto) {
JobApplicationResponseDTO savedJob = service.saveJobApplication(dto);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(
						new ApiResponseDTO<>(true, "Job Application Added Successfully", savedJob));
	}
	
	@Operation(
		    summary = "Get All Jobs",
		    description = "Fetch all Jobs."
		)
	@GetMapping
	public ResponseEntity<ApiResponseDTO<List<JobApplicationResponseDTO>>> getAllJobs() {
	    List<JobApplicationResponseDTO> jobs = service.showAllJobs();
	    return ResponseEntity.ok(
	            new ApiResponseDTO<>(
	                    true,
	                    "All jobs fetched successfully",
	                    jobs
	            )
	    );
	}
	
	@Operation(summary = "Get Job by ID",
			description = "Returns a Job Application using its ID")
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponseDTO<JobApplicationResponseDTO>> getJobById(@PathVariable Long id) {
		JobApplicationResponseDTO job = service.getApplicationById(id);
		
		return ResponseEntity.ok(
				new ApiResponseDTO<>(true, "Job fetched successfully", job));
	}
	@Operation(
		    summary = "Update details by ID",
		    description = "Update any details of Job Application."
		)
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponseDTO<JobApplicationResponseDTO>> updateJob(@PathVariable Long id, @Valid @RequestBody JobApplicationRequestDTO dto) {
		JobApplicationResponseDTO updated = service.updateApplicationDetails(id, dto);

	    return ResponseEntity.ok(
	            new ApiResponseDTO<>(
	                    true,
	                    "Job updated successfully",
	                    updated
	            )
	    );
	}
	
	@Operation(
		    summary = "Delete Job",
		    description = "Deletes Job Application by ID."
		)
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponseDTO<String>> deleteJob(@PathVariable Long id) {

	    service.deleteApplication(id);

	    return ResponseEntity.ok(
	            new ApiResponseDTO<>(
	                    true,
	                    "Job deleted successfully",
	                    null
	            )
	    );
	}
	
	
	@Operation(
		    summary = "Pagination & Sorting",
		    description = "Retrieve job applications with pagination and sorting support."
		)
	@GetMapping("/page")
	public PageResponse<JobApplicationResponseDTO> getJobs(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size,
			@RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "asc") String direction){
		
		return service.getAllJobsWithPagination(page, size, sortBy, direction);
	}
	
	@Operation(
		    summary = "Search by Company",
		    description = "Returns jobs whose company name contains the given keyword."
		)
	@GetMapping("/search/company")
	public List<JobApplicationResponseDTO> searchCompany(@RequestParam String companyName){
		return service.searchByCompanyName(companyName);
	}
	
	@Operation(
		    summary = "Search Jobs by Status",
		    description = "Returns jobs based on status."
		)
	@GetMapping("/search/status")
	public List<JobApplicationResponseDTO> searchByStatus(@RequestParam String status){
		return service.findByApplicationStatus(status);
	}
	
	@Operation(
		    summary = "Search Jobs by location",
		    description = "Returns jobs based on specific location."
		)
	@GetMapping("/search/location")
	public List<JobApplicationResponseDTO> searchByLocation(@RequestParam String location){
		return service.findByLocation(location);
	}
	
	@Operation(
		    summary = "Search Job by company name and status",
		    description = "Returns job by company Name and status."
		)
	@GetMapping("/search/filter")
	public List<JobApplicationResponseDTO> searchByCompanyAndStatus(@RequestParam String companyName, @RequestParam String status){
		return service.findByCompanyNameAndApplicationStatus(companyName, status);
	}
	
	@Operation(
		    summary = "Search Jobs by Minimum Package",
		    description = "Returns all jobs having package greater than the specified amount."
		)
	@GetMapping("/search/package")
	public List<JobApplicationResponseDTO> searchByPackageGreaterThan(@RequestParam double packageOffered){
		return service.findByPackageOfferedGreaterThan(packageOffered);
	}
	
	@Operation(
		    summary = "Search Companies by Prefix",
		    description = "Search the company Name by any prefix."
		)
	@GetMapping("/search/company/start")
	public List<JobApplicationResponseDTO> searchByStartingWith(@RequestParam String prefix){
		return service.findByCompanyNameStartsWith(prefix);
	}
	
	@Operation(
		    summary = "Search Companies by Suffix",
		    description = "Search the company Name by any suffix."
		)
	@GetMapping("/search/company/end")
	public List<JobApplicationResponseDTO> searchByEndingWith(@RequestParam String suffix){
		return service.findByCompanyNameEndingWith(suffix);
	}
	
	@Operation(
		    summary = "Search Jobs Between Dates",
		    description = "Search the jobs between the particular Dates."
		)
	@GetMapping("/search/date")
	public List<JobApplicationResponseDTO> searchBetweenDate(@RequestParam LocalDate start,
	       @RequestParam LocalDate end){
		return service.findByApplicationDateBetween(start, end);
	}
	
	@Operation(
		    summary = "Top 3 Highest Package Jobs",
		    description = "Returns the three job applications offering the highest package."
		)
	@GetMapping("/top3/package")
	public List<JobApplicationResponseDTO> getTop3HighestPackageJobs() {
	    return service.findTop3ByOrderByPackageOfferedDesc();
	}
	
	@Operation(
		    summary = "Returns the most recently applied job",
		    description = "Search the latest job you applied for."
		)
	@GetMapping("/latest")
	public JobApplicationResponseDTO getLatestApplication() {
	    return service.findFirstByOrderByApplicationDateDesc();
	}
	
	@Operation(
		    summary = "Get All Job Applications (JPQL)",
		    description = "Returns all job applications using a JPQL query.."
		)
	@GetMapping("/jpql/all")
	public List<JobApplicationResponseDTO> getAllJobsJPQL(){
		return service.getAllJobsJPQL();
	}
	
	@Operation(
		    summary = "Get Jobs with Package Greater Than",
		    description = "Returns job applications whose offered package is greater than the specified value."
		)
	@GetMapping("/jpql/package")
	public List<JobApplicationResponseDTO> packageGreaterThan(@RequestParam double packageOffered){
		return service.getJobsGreaterThanPackage(packageOffered);
	}
	
	@Operation(
		    summary = "Update the Status",
		    description = "Update the Job status using id."
		)
	@PatchMapping("/status/{id}")
	public ResponseEntity<ApiResponseDTO<Integer>> updateApplicationStatus(
	        @PathVariable Long id,
	        @RequestParam String status) {

	    Integer rows = service.updateApplicationStatus(id, status);

	    return ResponseEntity.ok(
	            new ApiResponseDTO<>(
	                    true,
	                    "Application status updated successfully",
	                    rows
	            ));
	}
	
	@Operation(
		    summary = "Get the count of job based on status",
		    description = "Returns the number of job applications grouped by application status."
		)
	@GetMapping("/native/status-count")
	public List<Object[]> getStatusCount() {
	    return service.countApplicationsByStatus();
	}
	
	@Operation(
		    summary = "Delete the job by status",
		    description = "Delete the job by status like regretted or expired."
		)
	@DeleteMapping("/status/delete")
	public ResponseEntity<ApiResponseDTO<Void>> deleteByStatus(@RequestParam String status) {
	    service.deleteByStatus(status);
	    return ResponseEntity.ok(
	    	    new ApiResponseDTO<>(
	    	            true,
	    	            "Applications deleted successfully",
	    	            null
	    	        )
	    	    );
	}
	
	@Operation(
		    summary = "Dashboard Statistics",
		    description = "Returns dashboard metrics like total applications, average package, highest package and lowest package."
		)
	@GetMapping("/dashboard/statistics")
	public ResponseEntity<ApiResponseDTO<DashboardStatisticsDTO>> getDashboardStatistics(){
		DashboardStatisticsDTO statistics = service.getDashboardStatistics();
		
		return ResponseEntity.ok(
				new ApiResponseDTO<>(true, "Dashboard statistics fetched successfully", statistics));
	}
	
	
}
