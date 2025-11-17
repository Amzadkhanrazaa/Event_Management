package com.example.EventManagementSystem.dto;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class BookingResponseDTO {
    private Long id;
    private Long userId;
    private Long eventId;
    private String status;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	@Override
	public String toString() {
		return "BookingResponseDTO [id=" + id + ", userId=" + userId + ", eventId=" + eventId + ", status=" + status
				+ "]";
	}
	public BookingResponseDTO(Long id, Long userId, Long eventId, String status) {
		super();
		this.id = id;
		this.userId = userId;
		this.eventId = eventId;
		this.status = status;
	}
	public BookingResponseDTO() {
		super();
	}
}
