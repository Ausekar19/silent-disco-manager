package com.example.silentdisco.repostory;


import com.example.silentdisco.model1.Headphone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HeadphoneRepository extends JpaRepository<Headphone, Long> {

    // Find only available headphones
    List<Headphone> findByAvailableTrue();
}
