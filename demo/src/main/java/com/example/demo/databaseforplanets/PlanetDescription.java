package com.example.demo.databaseforplanets;

import com.example.demo.entity.PlanetDescriptionEntity;
import com.example.demo.entity.PlanetsEntity;
import com.example.demo.repository.PlanetDescriptionRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;

@Component
@RequestMapping(value="/planets-description")
public class PlanetDescription {
    @Autowired
    private PlanetDescriptionRepository planetDescriptionRepository;

    @PostConstruct
    public void init() {
        if (planetDescriptionRepository.count() == 0) {
            planetDescriptionRepository.save(new PlanetDescriptionEntity(1L, "Mercury", "The hot planet in the Solar System"));
            planetDescriptionRepository.save(new PlanetDescriptionEntity(2L, "Venus", "Tried to be the second Earth"));
            planetDescriptionRepository.save(new PlanetDescriptionEntity(3L, "Earth", "Our planet"));
            planetDescriptionRepository.save(new PlanetDescriptionEntity(4L, "Mars", "The Red Planet"));
            planetDescriptionRepository.save(new PlanetDescriptionEntity(5L, "Jupiter", "The big brother of Earth"));
            planetDescriptionRepository.save(new PlanetDescriptionEntity(6L, "Saturn", "Planet with rings"));
            planetDescriptionRepository.save(new PlanetDescriptionEntity(7L, "Uranus", "Not as cold as Neptune"));
            planetDescriptionRepository.save(new PlanetDescriptionEntity(8L, "Neptune", "The coldest one"));
        }
    }
}