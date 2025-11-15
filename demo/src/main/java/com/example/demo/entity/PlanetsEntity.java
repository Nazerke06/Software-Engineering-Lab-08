package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "planets")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PlanetsEntity {
    @Id
//    @OneToMany(mappedBy = "planet-list", cascade = CascadeType.ALL)
    private Long id;
    private String name;
    private boolean life;

//    @OneToMany(mappedBy = "planet", cascade = CascadeType.ALL)
//    private List<UniverseTravellingEntity> travels;
}

