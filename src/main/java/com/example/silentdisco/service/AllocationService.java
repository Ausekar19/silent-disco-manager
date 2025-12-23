package com.example.silentdisco.service;


import com.example.silentdisco.model1.Allocation;

import com.example.silentdisco.model1.Event;
import com.example.silentdisco.model1.Headphone;
import com.example.silentdisco.model1.customer;
import com.example.silentdisco.repostory.AllocationRepository;
import com.example.silentdisco.repostory.CustomerRepository;
import com.example.silentdisco.repostory.EventRepository;
import com.example.silentdisco.repostory.HeadphoneRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class AllocationService {

    private final EventRepository eventRepository;
    private final CustomerRepository customerRepository;
    private final HeadphoneRepository headphoneRepository;
    private final AllocationRepository allocationRepository;

    public AllocationService(EventRepository eventRepository,
                             CustomerRepository customerRepository,
                             HeadphoneRepository headphoneRepository,
                             AllocationRepository allocationRepository) {
        this.eventRepository = eventRepository;
        this.customerRepository = customerRepository;
        this.headphoneRepository = headphoneRepository;
        this.allocationRepository = allocationRepository;
    }

    /**
     * Allocate available headphones to customers for a given event.
     * Uses round-robin channel assignment to balance load across channels.
     */
    @Transactional
    public List<Allocation> allocateForEvent(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));

        List<customer> customers = customerRepository.findAll();
        List<Headphone> availableHeadphones = headphoneRepository.findByAvailableTrue();

        if (customers.isEmpty()) {
            throw new RuntimeException("No customers found to allocate headphones");
        }

        if (availableHeadphones.isEmpty()) {
            throw new RuntimeException("No headphones available for allocation");
        }

        int maxChannels = 3; // you can later make this configurable
        int channel = 1;

        List<Allocation> results = new ArrayList<>();

        Iterator<Headphone> hpIterator = availableHeadphones.iterator();

        for (customer cust : customers) {
            if (!hpIterator.hasNext()) {
                // no more headphones available
                break;
            }

            Headphone hp = hpIterator.next();

            // Round-robin channel allocation: 1 → 2 → 3 → 1 → ...
            int assignedChannel = channel;
            channel++;
            if (channel > maxChannels) {
                channel = 1;
            }

            hp.setFrequencyChannel(assignedChannel);
            hp.setAvailable(false); // now in-use
            headphoneRepository.save(hp);

            Allocation allocation = new Allocation(
                    event,
                    cust,
                    hp,
                    assignedChannel,
                    LocalDateTime.now()
            );

            allocationRepository.save(allocation);
            results.add(allocation);
        }

        return results;
    }

    /**
     * Returns analytics for an event:
     * - total participants (allocations count)
     * - channel usage distribution
     * - average battery level of used headphones
     */
    public Map<String, Object> getEventStats(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));

        List<Allocation> allocations = allocationRepository.findByEvent(event);

        int total = allocations.size();

        Map<Integer, Integer> channelCounts = new HashMap<>();
        int totalBattery = 0;

        for (Allocation allocation : allocations) {
            int ch = allocation.getAssignedChannel();
            channelCounts.put(ch, channelCounts.getOrDefault(ch, 0) + 1);

            totalBattery += allocation.getHeadphone().getBatteryLevel();
        }

        double avgBattery = total == 0 ? 0.0 : (double) totalBattery / total;

        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("eventId", event.getId());
        stats.put("eventName", event.getName());
        stats.put("participants", total);
        stats.put("channelUsage", channelCounts);
        stats.put("averageBattery", avgBattery);

        return stats;
    }
}

