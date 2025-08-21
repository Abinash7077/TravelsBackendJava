
package net.smtravels.models;
import  lombok.*;

import javax.persistence.*;

@Entity
@Table(name="cars")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String fuelType;
    private String personAllowed;
    private String maxSpeed;
    private String rupeesPerKm;
    private String bagAllowed;
    private String imgUrl;

}
