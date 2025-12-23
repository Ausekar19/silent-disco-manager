package com.example.silentdisco.model1;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "events") // 'event' is sometimes reserved word, so safer
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private LocalDateTime startTime;
    private int maxHeadphones;

    private String theme; // e.g. "Bollywood vs EDM"

    public Event() {
    }

    public Event(String name, String location, LocalDateTime startTime,
                 int maxHeadphones, String theme) {
        this.name = name;
        this.location = location;
        this.startTime = startTime;
        this.maxHeadphones = maxHeadphones;
        this.theme = theme;
    }

    public Long getId() {
        return id;
    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public int getMaxHeadphones() {
		return maxHeadphones;
	}

	public void setMaxHeadphones(int maxHeadphones) {
		this.maxHeadphones = maxHeadphones;
	}

	public String getTheme() {
		return theme;
	}

	public void setTheme(String theme) {
		this.theme = theme;
	}
}
