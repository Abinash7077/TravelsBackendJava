package net.smtravels.dto.Requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UploadData {
    private String type;
    private String name;
    private Boolean isAC;
    private Integer seater;
    private Boolean isManual;
    private Integer noOfLargeBag;
    private Integer noOfSmallBag;
    private String fuelType;
    private Integer personAllowed;
    private Integer maxSpeed;
    private Double rupeesPerKm;
    private Integer bagAllowed;
    private String placeName;
    private Integer daysStay;
    private Integer nightStay;
    private Integer maxPersonAllowed;
    private Double fees;
    private Integer noOfSharing;
    private Double rating;
    private String location;
}