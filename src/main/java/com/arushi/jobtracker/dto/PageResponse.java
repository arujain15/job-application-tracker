package com.arushi.jobtracker.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResponse<T> {
	private List<T> content;
	private int currentPage;
	private long totalElements;
	private int totalPages;
	private int pageSize;
	private boolean first;
	private boolean last;
	private boolean hasNext;
	private boolean hasPrevious;
}
