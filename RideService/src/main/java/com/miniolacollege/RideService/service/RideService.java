package com.miniolacollege.RideService.service;

import com.miniolacollege.RideService.models.Ride;
import com.miniolacollege.RideService.repo.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    public Ride createRide(Ride ride) {
        return rideRepository.save(ride);
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    public Optional<Ride> getRideById(Long rideId) {
        return rideRepository.findById(rideId);
    }

    public void deleteRide(Long rideId) {
        rideRepository.deleteById(rideId);
    }

}
