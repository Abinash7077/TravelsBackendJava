package net.smtravels.models;


import javax.persistence.*;
import lombok.*;
@Entity
@Table(name="travel_lists")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TravelItem {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
private String name;
private String cityName;
private String  fieldDetails;
private String description;
private String imgUrl;
private String vehicleType;

}
