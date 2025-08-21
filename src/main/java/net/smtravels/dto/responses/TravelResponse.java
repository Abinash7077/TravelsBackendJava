package net.smtravels.dto.responses;

import net.smtravels.dto.BikeDto;
import net.smtravels.dto.CarDto;
import net.smtravels.dto.PlaceDto;

import java.util.List;

public class TravelResponse {
    private List<CarDto> cars;
    private List<BikeDto> bikes;
    private List<PlaceDto> places;
    private List<PlaceDto> topPlaces;

    // Constructors
    public TravelResponse() {}

    private TravelResponse(TravelResponseBuilder builder) {
        this.cars = builder.cars;
        this.bikes = builder.bikes;
        this.places = builder.places;
        this.topPlaces = builder.topPlaces;
    }

    // ✅ Static builder method
    public static TravelResponseBuilder builder() {
        return new TravelResponseBuilder();
    }

    // ✅ Builder class
    public static class TravelResponseBuilder {
        private List<CarDto> cars;
        private List<BikeDto> bikes;
        private List<PlaceDto> places;
        private List<PlaceDto> topPlaces;

        private TravelResponseBuilder() {}

        public TravelResponseBuilder cars(List<CarDto> cars) {
            this.cars = cars;
            return this;
        }

        public TravelResponseBuilder bikes(List<BikeDto> bikes) {
            this.bikes = bikes;
            return this;
        }

        public TravelResponseBuilder places(List<PlaceDto> places) {
            this.places = places;
            return this;
        }

        public TravelResponseBuilder topPlaces(List<PlaceDto> topPlaces) {
            this.topPlaces = topPlaces;
            return this;
        }

        public TravelResponse build() {
            return new TravelResponse(this);
        }
    }

    // Getters and Setters
    public List<CarDto> getCars() {
        return cars;
    }

    public void setCars(List<CarDto> cars) {
        this.cars = cars;
    }

    public List<BikeDto> getBikes() {
        return bikes;
    }

    public void setBikes(List<BikeDto> bikes) {
        this.bikes = bikes;
    }

    public List<PlaceDto> getPlaces() {
        return places;
    }

    public void setPlaces(List<PlaceDto> places) {
        this.places = places;
    }

    public List<PlaceDto> getTopPlaces() {
        return topPlaces;
    }

    public void setTopPlaces(List<PlaceDto> topPlaces) {
        this.topPlaces = topPlaces;
    }
}