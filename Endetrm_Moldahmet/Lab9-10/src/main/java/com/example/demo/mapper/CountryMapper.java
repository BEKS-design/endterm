package com.example.demo.mapper;

import com.example.demo.dto.CountryDto;
import com.example.demo.entity.Country;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CountryMapper {
    CountryDto toDto(Country country);

    Country toEntity(CountryDto countryDto);

    List<CountryDto> toDtoList(List<Country> countries);

    List<Country> toEntityList(List<CountryDto> countryDtos);
}
