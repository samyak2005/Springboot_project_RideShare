package org.example.rideshare.service;

import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.dto.RideResponse;
import org.example.rideshare.exception.BadRequestException;
import org.example.rideshare.exception.NotFoundException;
import org.example.rideshare.model.Ride;
import org.example.rideshare.model.User;
import org.example.rideshare.repository.RideRepository;
import org.example.rideshare.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepo;

    @Autowired
    private UserRepository userRepo;


    public RideResponse createRide(CreateRideRequest req) {
        String username = getCurrentUsername();
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("user not found"));

        Ride ride = new Ride(user.getId(), req.getPickupLocation(), req.getDropLocation());
        Ride saved = rideRepo.save(ride);

        return RideResponse.fromRide(saved);
    }

    public List<RideResponse> getUserRides() {
        String username = getCurrentUsername();
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("user not found"));

        List<Ride> rides = rideRepo.findByUserId(user.getId());
        return rides.stream()
                .map(RideResponse::fromRide)
                .collect(Collectors.toList());
    }


    public List<RideResponse> getPendingRides() {
        List<Ride> rides = rideRepo.findByStatus("REQUESTED");
        return rides.stream()
                .map(RideResponse::fromRide)
                .collect(Collectors.toList());
    }

    public RideResponse acceptRide(String rideId) {
        String username = getCurrentUsername();
        User driver = userRepo.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("driver not found"));

        Ride ride = rideRepo.findById(rideId)
                .orElseThrow(() -> new NotFoundException("ride not found"));

        if (!"REQUESTED".equals(ride.getStatus())) {
            throw new BadRequestException("ride not in requested status");
        }

        ride.setDriverId(driver.getId());
        ride.setStatus("ACCEPTED");

        Ride updated = rideRepo.save(ride);
        return RideResponse.fromRide(updated);
    }

    public RideResponse completeRide(String rideId) {
        Ride ride = rideRepo.findById(rideId)
                .orElseThrow(() -> new NotFoundException("ride not found"));

        if (!"ACCEPTED".equals(ride.getStatus())) {
            throw new BadRequestException("ride must be accepted first");
        }

        ride.setStatus("COMPLETED");

        Ride updated = rideRepo.save(ride);
        return RideResponse.fromRide(updated);
    }


    private String getCurrentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getName();
    }
}
