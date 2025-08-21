package net.smtravels.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.bytebuddy.dynamic.loading.InjectionClassLoader;

import javax.persistence.*;

@Entity
@Table(name = "place")

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Place {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "place_name")
    private String placeName;

    @Column(name = "days_stay")
    private String daysStay;

    @Column(name = "night_stay")
    private String nightStay;

    @Column(name = "max_person_allowed")
    private String maxPersonAllowed;

    private Float fees;

    @Column(name = "no_of_sharing")
    private String noOfSharing;

    private Double rating;

    private String location;

    @Column(name = "img_url")
    private String imgUrl;
    public Double getRating() {
        return rating;
    }
}
