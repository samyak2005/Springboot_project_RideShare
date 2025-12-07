package org.example.rideshare.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateRideRequest {
    @NotBlank(message = "pickup location required")
    private String pickupLocation;

    @NotBlank(message = "drop location required")
    private String dropLocation;
}
