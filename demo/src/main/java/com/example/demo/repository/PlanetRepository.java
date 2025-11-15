package com.example.demo.repository;

import com.example.demo.entity.PlanetsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanetRepository extends JpaRepository<PlanetsEntity, Long> {
}
