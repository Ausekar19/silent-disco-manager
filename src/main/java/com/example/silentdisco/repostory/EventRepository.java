package com.example.silentdisco.repostory;



import com.example.silentdisco.model1.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
