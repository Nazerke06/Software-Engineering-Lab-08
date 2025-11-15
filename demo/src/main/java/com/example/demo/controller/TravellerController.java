package com.example.demo.controller;

import com.example.demo.dto.TravellerDto;
import com.example.demo.service.TravellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/travellers")
public class TravellerController {

    private final TravellerService travellerService;

    @GetMapping
    public ResponseEntity<?> getTravellers() {
        List<TravellerDto> travellers = travellerService.getTravellers();
        if (travellers.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return ResponseEntity.ok(travellers);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTravellerById(@PathVariable Long id) {
        TravellerDto traveller = travellerService.getTravellerById(id);
        if (traveller == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(traveller);
    }

    @PostMapping
    public ResponseEntity<?> addTraveller(@RequestBody TravellerDto travellerDto) {
        TravellerDto createdTraveller = travellerService.addTraveller(travellerDto);
        return new ResponseEntity<>(createdTraveller, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTraveller(@PathVariable Long id, @RequestBody TravellerDto travellerDto) {
        TravellerDto updatedTraveller = travellerService.updateTraveller(id, travellerDto);
        if (updatedTraveller == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(updatedTraveller);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTraveller(@PathVariable Long id) {
        boolean deleted = travellerService.deleteTraveller(id);
        if (!deleted) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
