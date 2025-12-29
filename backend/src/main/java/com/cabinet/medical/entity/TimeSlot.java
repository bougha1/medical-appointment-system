package com.cabinet.medical.entity;

import java.time.LocalDateTime;

import com.cabinet.medical.exception.SlotNotBookableException;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Version;

@Entity
public class TimeSlot {

    @Id @GeneratedValue
    private Long id;

    @ManyToOne(optional = false)
    private Doctor doctor;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @Enumerated(EnumType.STRING)
    private SlotStatus status = SlotStatus.AVAILABLE;

    @Version
    private Long version;
    
    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public LocalDateTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}

	public SlotStatus getStatus() {
		return status;
	}

	public void setStatus(SlotStatus status) {
		this.status = status;
	}

	public Long getVersion() {
		return version;
	}

	public void setVersion(Long version) {
		this.version = version;
	}

    // ---- LOGIQUE MÉTIER ----
    public boolean isBookable() {
        return status == SlotStatus.AVAILABLE
            && startTime.isAfter(LocalDateTime.now());
    }

    public void book() {
        if (!isBookable()) {
            throw new SlotNotBookableException();
        }
        this.status = SlotStatus.BOOKED;
    }

}

