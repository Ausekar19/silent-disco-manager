package com.example.silentdisco.repostory;



import com.example.silentdisco.model1.customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<customer, Long> {
    // you can add custom query methods later if needed
}
