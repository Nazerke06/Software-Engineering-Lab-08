package com.example.demo.service;

import com.example.demo.dto.TravellerDto;
import com.example.demo.entity.PlanetDescriptionEntity;
import com.example.demo.entity.PlanetsEntity;
import com.example.demo.entity.TravellerEntity;
import com.example.demo.mapper.TravellerMapper;
import com.example.demo.repository.PlanetDescriptionRepository;
import com.example.demo.repository.PlanetRepository;
import com.example.demo.repository.TravellerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TravellerServiceImpl implements TravellerService {

    private final TravellerRepository repository;
    private final PlanetRepository planetRepository;
    private final PlanetDescriptionRepository planetDescriptionRepository;
    private final TravellerMapper travellerMapper;

    @Override
    public List<TravellerDto> getTravellers() {
        return repository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public TravellerDto addTraveller(TravellerDto dto) {
        TravellerEntity entity = toEntity(dto);
        TravellerEntity saved = repository.save(entity);
        return toDto(saved);
    }

    @Override
    public TravellerDto getTravellerById(Long id) {
        return repository.findById(id)
                .map(this::toDto)
                .orElse(null);
    }

    @Override
    public TravellerDto updateTraveller(Long id, TravellerDto dto) {
        if (!repository.existsById(id)) {
            return null;
        }

        TravellerEntity entity = toEntity(dto);
        entity.setId(id);

        TravellerEntity updated = repository.save(entity);
        return toDto(updated);
    }

    @Override
    public boolean deleteTraveller(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    private TravellerDto toDto(TravellerEntity entity) {

        PlanetsEntity planet = entity.getDestinationPlanet();

        PlanetDescriptionEntity description = entity.getPlanetDescriptions()
                .stream()
                .findFirst()
                .orElse(null);

        return TravellerDto.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .age(entity.getAge())
                .tripCost(entity.getTripCost())
                .distanceMiles(entity.getDistanceMiles())

                .planetId(planet != null ? planet.getId() : null)
                .planetName(planet != null ? planet.getName() : null)
                .planetLife(planet != null && planet.isLife())

                .planetDescription(description != null ? description.getDescription() : null)
                .planetDescriptionId(description != null ? description.getId() : null)
                .build();
    }

    private TravellerEntity toEntity(TravellerDto dto) {

        TravellerEntity entity = new TravellerEntity();

        entity.setId(dto.getId());
        entity.setFullName(dto.getFullName());
        entity.setAge(dto.getAge());
        entity.setTripCost(dto.getTripCost());
        entity.setDistanceMiles(dto.getDistanceMiles());

        if (dto.getPlanetId() != null) {
            PlanetsEntity planet = planetRepository.findById(dto.getPlanetId())
                    .orElseThrow(() -> new RuntimeException("Planet not found"));
            entity.setDestinationPlanet(planet);
        }
        if (dto.getPlanetDescriptionId() != null) {
            PlanetDescriptionEntity description = planetDescriptionRepository
                    .findById(dto.getPlanetDescriptionId())
                    .orElseThrow(() -> new RuntimeException("Planet description not found"));

            entity.getPlanetDescriptions().add(description);
        }

        return entity;
    }
}
