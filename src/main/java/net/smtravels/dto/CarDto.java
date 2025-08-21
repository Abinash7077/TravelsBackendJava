package net.smtravels.dto;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CarDto {
    private Long id;
    private String name;
    private String isAC;
    private String seater;
    private String isManual;
    private String noOfLargeBag;
    private String noOfSmallBag;
    private String imgUrl;
}
