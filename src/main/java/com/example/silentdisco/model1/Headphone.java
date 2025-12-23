package com.example.silentdisco.model1;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Headphone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;           // e.g. "HP-001"
    private int frequencyChannel;  // 1, 2, 3...
    private int batteryLevel;      // 0–100 %
    private boolean available;     // true if free to use

    public Headphone() {
    }

    public Headphone(String code, int frequencyChannel, int batteryLevel, boolean available) {
        this.code = code;
        this.frequencyChannel = frequencyChannel;
        this.batteryLevel = batteryLevel;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public int getFrequencyChannel() {
		return frequencyChannel;
	}

	public void setFrequencyChannel(int frequencyChannel) {
		this.frequencyChannel = frequencyChannel;
	}

	public int getBatteryLevel() {
		return batteryLevel;
	}

	public void setBatteryLevel(int batteryLevel) {
		this.batteryLevel = batteryLevel;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}
}
