package com.example.EventManagementSystem.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class EventRequestDTO {
    @NotBlank(message = "Event name is required")
    private String name;

    @NotBlank(message = "Venue is required")
    private String venue;

    @Future(message = "Event date must be in the future")
    private LocalDate date;

    @Min(value = 1, message = "Capacity must be at least 1")
    private int capacity;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public EventRequestDTO(@NotBlank(message = "Event name is required") String name,
			@NotBlank(message = "Venue is required") String venue,
			@Future(message = "Event date must be in the future") LocalDate date,
			@Min(value = 1, message = "Capacity must be at least 1") int capacity) {
		super();
		this.name = name;
		this.venue = venue;
		this.date = date;
		this.capacity = capacity;
	}

	public EventRequestDTO() {
		super();
	}

	@Override
	public String toString() {
		return "EventRequestDTO [name=" + name + ", venue=" + venue + ", date=" + date + ", capacity=" + capacity + "]";
	}
    
}