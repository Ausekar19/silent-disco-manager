package com.example.silentdisco.model1;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

@Entity
public class Allocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Event event;

    @ManyToOne
    private customer customer;

    @ManyToOne
    private Headphone headphone;

    private int assignedChannel;
    private LocalDateTime allocatedAt;

    public Allocation() {
    }

    public Allocation(Event event, customer customer, Headphone headphone,
                      int assignedChannel, LocalDateTime allocatedAt) {
        this.event = event;
        this.customer = customer;
        this.headphone = headphone;
        this.assignedChannel = assignedChannel;
        this.allocatedAt = allocatedAt;
    }

    public Long getId() {
        return id;
    }

	public Event getEvent() {
		return event;
	}

	public void setEvent(Event event) {
		this.event = event;
	}

	public customer getCustomer() {
		return customer;
	}

	public void setCustomer(customer customer) {
		this.customer = customer;
	}

	public Headphone getHeadphone() {
		return headphone;
	}

	public void setHeadphone(Headphone headphone) {
		this.headphone = headphone;
	}

	public int getAssignedChannel() {
		return assignedChannel;
	}

	public void setAssignedChannel(int assignedChannel) {
		this.assignedChannel = assignedChannel;
	}

	public LocalDateTime getAllocatedAt() {
		return allocatedAt;
	}

	public void setAllocatedAt(LocalDateTime allocatedAt) {
		this.allocatedAt = allocatedAt;
	}
}
