package com.example.silentdisco.repostory;



import com.example.silentdisco.model1.Allocation;
import com.example.silentdisco.model1.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AllocationRepository extends JpaRepository<Allocation, Long> {

    // Get all allocations for a given event
    List<Allocation> findByEvent(Event event);
}
