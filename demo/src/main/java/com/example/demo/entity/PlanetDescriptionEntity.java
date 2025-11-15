package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="planetdescription")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlanetDescriptionEntity {
    @Id
    private Long id;
    private String name;
    private String description;

}
