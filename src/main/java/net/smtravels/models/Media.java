/*package net.smtravels.models;

import com.example.travelapp.enums.MediaType;
import com.example.travelapp.enums.TravelType;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "media")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Media {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // which kind of item this media belongs to
    @Enumerated(EnumType.STRING)
    private TravelType ownerType; // CAR, BIKE, PLACE

    private Long ownerId;         // id of Car/Bike/Place

    @Enumerated(EnumType.STRING)
    private MediaType mediaType;  // IMAGE or VIDEO

    private String publicId;
    private String url;
    private String format;
    private Long bytes;
    private Integer width;
    private Integer height;
    private Double durationSec;

    private Instant uploadedAt;
}
*/