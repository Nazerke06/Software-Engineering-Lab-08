package com.example.demo.repository;

import com.example.demo.entity.PlanetDescriptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanetDescriptionRepository extends JpaRepository<PlanetDescriptionEntity, Long> {
}
