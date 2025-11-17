package com.example.EventManagementSystem.dto;

import java.time.LocalDate;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class EventResponseDTO {
    private Long id;
    private String name;
    private String venue;
    private LocalDate date;
    private int capacity;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
	@Override
	public String toString() {
		return "EventResponseDTO [id=" + id + ", name=" + name + ", venue=" + venue + ", date=" + date + ", capacity="
				+ capacity + "]";
	}
	public EventResponseDTO(Long id, String name, String venue, LocalDate date, int capacity) {
		super();
		this.id = id;
		this.name = name;
		this.venue = venue;
		this.date = date;
		this.capacity = capacity;
	}
	public EventResponseDTO() {
		super();
	}
}