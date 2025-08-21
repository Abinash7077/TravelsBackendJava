package net.smtravels.mapper;

import net.smtravels.dto.PlaceDto;
import net.smtravels.models.Place;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PlaceMapper {
    PlaceDto toDto(Place place);
    List<PlaceDto> toDtoList(List<Place> places);
}
