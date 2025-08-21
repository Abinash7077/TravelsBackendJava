package net.smtravels.mapper;

import net.smtravels.dto.BikeDto;
import net.smtravels.models.Bike;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BikeMapper {
    BikeDto toDto(Bike bike);
    List<BikeDto> toDtoList(List<Bike> bikes);
}
