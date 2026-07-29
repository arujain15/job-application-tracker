package com.arushi.jobtracker.dto;

public class DashboardStatisticsDTO {
	private Long totalApplications;
	private Double averagePackage;
	private Double highestPackage;
	private Double lowestPackage;
	
	
	public DashboardStatisticsDTO(Long totalApplications, Double averagePackage, Double highestPackage,
			Double lowestPackage) {
		this.totalApplications = totalApplications;
		this.averagePackage = averagePackage;
		this.highestPackage = highestPackage;
		this.lowestPackage = lowestPackage;
	}

	public DashboardStatisticsDTO() {
		super();
	}

	public Long getTotalApplications() {
		return totalApplications;
	}

	public void setTotalApplications(Long totalApplications) {
		this.totalApplications = totalApplications;
	}

	public Double getAveragePackage() {
		return averagePackage;
	}

	public void setAveragePackage(Double averagePackage) {
		this.averagePackage = averagePackage;
	}

	public Double getHighestPackage() {
		return highestPackage;
	}

	public void setHighestPackage(Double highestPackage) {
		this.highestPackage = highestPackage;
	}

	public Double getLowestPackage() {
		return lowestPackage;
	}

	public void setLowestPackage(Double lowestPackage) {
		this.lowestPackage = lowestPackage;
	}	
	
}
