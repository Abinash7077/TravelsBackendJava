package net.smtravels.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "upload_model")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UploadModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "type")
    private String type;

    @Column(name = "name")
    private String name;

    @Column(name = "is_ac")
    private Boolean isAC;

    @Column(name = "seater")
    private Integer seater;

    @Column(name = "is_manual")
    private Boolean isManual;

    @Column(name = "no_of_large_bag")
    private Integer noOfLargeBag;

    @Column(name = "no_of_small_bag")
    private Integer noOfSmallBag;

    @Column(name = "fuel_type")
    private String fuelType;

    @Column(name = "person_allowed")
    private Integer personAllowed;

    @Column(name = "max_speed")
    private Integer maxSpeed;

    @Column(name = "rupees_per_km")
    private Double rupeesPerKm;

    @Column(name = "bag_allowed")
    private Integer bagAllowed;

    @Column(name = "place_name")
    private String placeName;

    @Column(name = "days_stay")
    private Integer daysStay;

    @Column(name = "night_stay")
    private Integer nightStay;

    @Column(name = "max_person_allowed")
    private Integer maxPersonAllowed;

    @Column(name = "fees")
    private Double fees;

    @Column(name = "no_of_sharing")
    private Integer noOfSharing;

    @Column(name = "rating")
    private Double rating;

    @Column(name = "location")
    private String location;

    @Column(name = "img_url")
    private String imgUrl;

}
