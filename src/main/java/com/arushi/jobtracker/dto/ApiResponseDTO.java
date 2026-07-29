package com.arushi.jobtracker.dto;

import java.time.LocalDateTime;

public class ApiResponseDTO<T> {
	private boolean success;
	private String message;
	private T data;
	private LocalDateTime timestamp;
	
	public ApiResponseDTO(boolean success, String message, T data) {
		this.success = success;
		this.message = message;
		this.data = data;
		this.timestamp = LocalDateTime.now();
	}

	public boolean isSuccess() {
		return success;
	}

	public String getMessage() {
		return message;
	}

	public T getData() {
		return data;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	
	
	
	
}
