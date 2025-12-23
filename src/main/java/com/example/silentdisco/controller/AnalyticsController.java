package com.example.silentdisco.controller;


import com.example.silentdisco.model1.Allocation;
import com.example.silentdisco.service.AllocationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/allocations")
@CrossOrigin
public class AnalyticsController {

    private final AllocationService allocationService;

    public AnalyticsController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }

    // Trigger allocation for an event
    @PostMapping("/event/{eventId}")
    public List<Allocation> allocateForEvent(@PathVariable Long eventId) {
        return allocationService.allocateForEvent(eventId);
    }

    // Get stats/analytics for an event
    @GetMapping("/event/{eventId}/stats")
    public Map<String, Object> getEventStats(@PathVariable Long eventId) {
        return allocationService.getEventStats(eventId);
    }
}
