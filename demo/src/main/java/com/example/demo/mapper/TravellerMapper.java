//package com.example.demo.mapper;
//
//import com.example.demo.dto.TravellerDto;
//import com.example.demo.entity.TravellerEntity;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//import java.util.List;
//
//@Mapper(componentModel = "spring")
//public interface TravellerMapper {
//
//    @Mapping(source = "fullName", target = "name")
//    @Mapping(source = "age", target = ="your_age")
//    TravellerDto toDto(TravellerEntity travellerEntity);
//
//    @Mapping(source = "name", target = "fullName")
//    @Mapping(source = "age", target = ="age")
//    TravellerEntity toEntity(TravellerDto travellerEntity);
//
//    List<TravellerDto> toDtoList(List<TravellerEntity> travellerEntities);
//}

package com.example.demo.mapper;

import com.example.demo.dto.TravellerDto;
import com.example.demo.entity.PlanetsEntity;
import com.example.demo.entity.PlanetDescriptionEntity;
import com.example.demo.entity.TravellerEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface TravellerMapper {

    @Mapping(source = "destinationPlanet.id", target = "planetId")
    @Mapping(source = "destinationPlanet.name", target = "planetName")
    @Mapping(source = "destinationPlanet.life", target = "planetLife")
    @Mapping(target = "planetDescription", expression = "java(getFirstDescription(entity))")
    @Mapping(target = "planetDescriptionId", expression = "java(getFirstDescriptionId(entity))")
    TravellerDto toDto(TravellerEntity entity);

    @Mapping(target = "destinationPlanet", ignore = true)
    @Mapping(target = "planetDescriptions", ignore = true)
    TravellerEntity toEntity(TravellerDto dto);

    java.util.List<TravellerDto> toDtoList(java.util.List<TravellerEntity> entities);

    default String getFirstDescription(TravellerEntity e) {
        return e.getPlanetDescriptions().stream()
                .findFirst()
                .map(PlanetDescriptionEntity::getDescription)
                .orElse(null);
    }

    default Long getFirstDescriptionId(TravellerEntity e) {
        return e.getPlanetDescriptions().stream()
                .findFirst()
                .map(PlanetDescriptionEntity::getId)
                .orElse(null);
    }
}
