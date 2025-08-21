package net.smtravels.mapper;


import net.smtravels.dto.CarDto;

import net.smtravels.models.Car;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CarMapper {
  CarDto toDto(Car car);
  List<CarDto> toDtoList(List<Car> cars);
}
