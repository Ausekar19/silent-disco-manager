package com.example.silentdisco.config;



import com.example.silentdisco.model1.customer;
import com.example.silentdisco.model1.Headphone;
import com.example.silentdisco.model1.Event;
import com.example.silentdisco.repostory.CustomerRepository;
import com.example.silentdisco.repostory.HeadphoneRepository;
import com.example.silentdisco.repostory.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final HeadphoneRepository headphoneRepository;
    private final EventRepository eventRepository;

    public DataLoader(CustomerRepository customerRepository,
                      HeadphoneRepository headphoneRepository,
                      EventRepository eventRepository) {
        this.customerRepository = customerRepository;
        this.headphoneRepository = headphoneRepository;
        this.eventRepository = eventRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (customerRepository.count() == 0) {
            customerRepository.saveAll(Arrays.asList(
                    new customer("Parth", 23, "Bollywood", 8),
                    new customer("Aman", 24, "EDM", 9),
                    new customer("Riya", 22, "Lo-fi", 6),
                    new customer("Sneha", 21, "Bollywood", 7)
            ));
        }

        if (headphoneRepository.count() == 0) {
            headphoneRepository.saveAll(Arrays.asList(
                    new Headphone("HP-001", 1, 90, true),
                    new Headphone("HP-002", 1, 85, true),
                    new Headphone("HP-003", 2, 80, true),
                    new Headphone("HP-004", 2, 75, true),
                    new Headphone("HP-005", 3, 70, true),
                    new Headphone("HP-006", 3, 60, true)
            ));
        }

        if (eventRepository.count() == 0) {
            eventRepository.save(
                    new Event(
                            "Pune Silent Disco Night",
                            "FC Road Rooftop",
                            LocalDateTime.now().plusDays(1),
                            100,
                            "Bollywood vs EDM"
                    )
            );
        }
    }
}
