package com.example.demo.dto;

import com.example.demo.entity.PlanetsEntity;
import lombok.*;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TravellerDto {
    private Long id;
    private String fullName;
    private int age;
    private double tripCost;
    private Long distanceMiles;

    private Long planetId;
    private String planetName;
    private boolean planetLife;

    private String planetDescription;
    private Long planetDescriptionId;
}


