package com.example.demo.databaseforplanets;

import com.example.demo.entity.PlanetsEntity;
import com.example.demo.repository.PlanetRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PlanetsList {

    @Autowired
    private PlanetRepository planetRepository;

    @PostConstruct
    public void init() {
        if (planetRepository.count() == 0) {
            planetRepository.save(new PlanetsEntity(1L, "Mercury", false));
            planetRepository.save(new PlanetsEntity(2L, "Venus", false));
            planetRepository.save(new PlanetsEntity(3L, "Earth", true));
            planetRepository.save(new PlanetsEntity(4L, "Mars", false));
            planetRepository.save(new PlanetsEntity(5L, "Jupiter", false));
            planetRepository.save(new PlanetsEntity(6L, "Saturn", false));
            planetRepository.save(new PlanetsEntity(7L, "Uranus", false));
            planetRepository.save(new PlanetsEntity(8L, "Neptune", false));
        }
    }
}
