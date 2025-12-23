package com.example.silentdisco.model1;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class customer {

	

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;

    // Simple preference information
    private String preferredGenre; // e.g. "Bollywood", "EDM"
    private int energyLevel;       // 1-10

    public customer() {
    }

    public customer(String name, int age, String preferredGenre, int energyLevel) {
        this.name = name;
        this.age = age;
        this.preferredGenre = preferredGenre;
        this.energyLevel = energyLevel;
    }

    // Getters and setters (you can generate via IDE if you want)
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getPreferredGenre() {
		return preferredGenre;
	}

	public void setPreferredGenre(String preferredGenre) {
		this.preferredGenre = preferredGenre;
	}

	public int getEnergyLevel() {
		return energyLevel;
	}

	public void setEnergyLevel(int energyLevel) {
		this.energyLevel = energyLevel;
	}

	
	
	
}
