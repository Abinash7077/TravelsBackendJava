package net.smtravels.service.impl;

import net.smtravels.dto.BikeDto;
import net.smtravels.dto.CarDto;
import net.smtravels.dto.PlaceDto;
import net.smtravels.dto.Requests.TravelFilterRequest;
import net.smtravels.dto.responses.TravelResponse;
import net.smtravels.mapper.BikeMapper;
import net.smtravels.mapper.CarMapper;
import net.smtravels.mapper.PlaceMapper;
import net.smtravels.models.Place;
import net.smtravels.repositories.BikeRepository;
import net.smtravels.repositories.CarRepository;
import net.smtravels.repositories.PlaceRepository;
import net.smtravels.services.TravelService;
import net.smtravels.specification.BikeSpecification;
import net.smtravels.specification.CarSpecification;
import net.smtravels.specification.PlaceSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public  class TravelServiceImpl implements TravelService {

    private final CarRepository carRepo;
    private final BikeRepository bikeRepo;
    private final PlaceRepository placeRepo;
    private final CarMapper carMapper;
    private final BikeMapper bikeMapper;
    private final PlaceMapper placeMapper;

    // ✅ Manual constructor injection
    @Autowired
    public TravelServiceImpl(CarRepository carRepo,
                             BikeRepository bikeRepo,
                             PlaceRepository placeRepo,
                             CarMapper carMapper,
                             BikeMapper bikeMapper,
                             PlaceMapper placeMapper) {
        this.carRepo = carRepo;
        this.bikeRepo = bikeRepo;
        this.placeRepo = placeRepo;
        this.carMapper = carMapper;
        this.bikeMapper = bikeMapper;
        this.placeMapper = placeMapper;
    }

    @Override
    public TravelResponse getTravelDetails(TravelFilterRequest filter) {
        // ... rest of your method stays the same
        List<CarDto> cars = carMapper.toDtoList(
                carRepo.findAll(CarSpecification.filterBy(filter))
        );

        List<BikeDto> bikes = bikeMapper.toDtoList(
                bikeRepo.findAll(BikeSpecification.filterBy(filter))
        );

        List<Place> placeEntities = placeRepo.findAll(PlaceSpecification.filterBy(filter));
        List<PlaceDto> places = placeMapper.toDtoList(placeEntities);

        List<PlaceDto> topPlaces = placeEntities.stream()
                .sorted(Comparator.comparing(Place::getRating, Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(5)
                .map(placeMapper::toDto)
                .collect(Collectors.toList());

        if (topPlaces.isEmpty()) {
            topPlaces = placeEntities.stream()
                    .sorted(Comparator.comparing(Place::getRating, Comparator.nullsLast(Comparator.reverseOrder())))
                    .limit(5)
                    .map(placeMapper::toDto)
                    .collect(Collectors.toList());
        }

        return TravelResponse.builder()
                .cars(cars)
                .bikes(bikes)
                .places(places)
                .topPlaces(topPlaces)
                .build();
    }

}
