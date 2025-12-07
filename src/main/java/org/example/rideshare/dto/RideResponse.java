package org.example.rideshare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.rideshare.model.Ride;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideResponse {
    private String id;
    private String userId;
    private String driverId;
    private String pickupLocation;
    private String dropLocation;
    private String status;

    private LocalDateTime createdAt;

    public static RideResponse fromRide(Ride r) {
        return new RideResponse(
                r.getId(),
                r.getUserId(),
                r.getDriverId(),
                r.getPickupLocation(),
                r.getDropLocation(),
                r.getStatus(),
                r.getCreatedAt()
        );
    }
}
