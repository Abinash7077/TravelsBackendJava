package net.smtravels.dto;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor

public class PlaceDto {
    private Long id;
    private String placeName;
    private String daysStay;
    private String nightStay;
    private String maxPersonAllowed;
    private Float fees;
    private String noOfSharing;
    private String imgUrl;
    private String location;
    private Double rating;

}
