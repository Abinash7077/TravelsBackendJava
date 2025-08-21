package net.smtravels.dto;
import  lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BikeDto {
    private Long id;
    private String name;
    private String fuelType;
    private String personAllowed;
    private String maxSpeed;
    private String rupeesPerKm;
    private String bagAllowed;
    private String imgUrl;
}
