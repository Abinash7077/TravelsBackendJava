package net.smtravels.models;
import  lombok.*;

import javax.persistence.*;

@Entity
@Table(name="cars")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String isAC;
    private String seater;
    private String isManual;
    private String noOfLargeBag;
    private String noOfSmallBag;
    private String imgUrl;


}
