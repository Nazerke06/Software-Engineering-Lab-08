package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "travellers")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TravellerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "age")
    private int age;


    @Column(name = "trip_cost")
    private double tripCost;

    @Column(name = "distance_miles")
    private Long distanceMiles;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "planet_id")
    private PlanetsEntity destinationPlanet;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "planet_description_mapping",
            joinColumns = @JoinColumn(name = "planet_id"),
            inverseJoinColumns = @JoinColumn(name = "description_id")
    )
    private Set<PlanetDescriptionEntity> planetDescriptions = new HashSet<>();


}
