package com.example.EventManagementSystem.dto;

import jakarta.validation.constraints.NotNull;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class BookingRequestDTO {
    public BookingRequestDTO(@NotNull(message = "User ID is required") Long userId,
			@NotNull(message = "Event ID is required") Long eventId, String status) {
		super();
		this.userId = userId;
		this.eventId = eventId;
		this.status = status;
	}

	@Override
	public String toString() {
		return "BookingRequestDTO [userId=" + userId + ", eventId=" + eventId + ", status=" + status + "]";
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Event ID is required")
    private Long eventId;

    private String status; // e.g., CONFIRMED, CANCELLED

	public BookingRequestDTO() {
		super();
	}
    
}