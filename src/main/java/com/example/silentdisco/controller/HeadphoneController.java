package com.example.silentdisco.controller;



import com.example.silentdisco.model1.Headphone;
import com.example.silentdisco.repostory.HeadphoneRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/headphones")
@CrossOrigin
public class HeadphoneController {

    private final HeadphoneRepository headphoneRepository;

    public HeadphoneController(HeadphoneRepository headphoneRepository) {
        this.headphoneRepository = headphoneRepository;
    }

    @GetMapping
    public List<Headphone> getAllHeadphones() {
        return headphoneRepository.findAll();
    }

    @PostMapping
    public Headphone createHeadphone(@RequestBody Headphone hp) {
        return headphoneRepository.save(hp);
    }
}
