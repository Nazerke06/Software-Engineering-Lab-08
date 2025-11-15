package com.example.demo.controller;

import com.example.demo.entity.PlanetDescriptionEntity;
import com.example.demo.repository.PlanetDescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/planets-description")
public class PlanetDescriptionController {

    @Autowired
    private PlanetDescriptionRepository planetDescriptionRepository;

    @GetMapping
    public List<PlanetDescriptionEntity> getAllPlanets() {
        return planetDescriptionRepository.findAll();
    }
}

