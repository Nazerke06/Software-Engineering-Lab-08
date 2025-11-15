package com.example.demo.service;

import com.example.demo.dto.TravellerDto;

import java.util.List;

public interface TravellerService {

    List<TravellerDto> getTravellers();
    TravellerDto addTraveller(TravellerDto dto);
    TravellerDto getTravellerById(Long id);
    TravellerDto updateTraveller(Long id, TravellerDto dto);
    boolean deleteTraveller(Long id);
}
