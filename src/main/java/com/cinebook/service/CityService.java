package com.cinebook.service;

import com.cinebook.entity.City;
import com.cinebook.repository.CityRepository;
import org.springframework.stereotype.Service;
import com.cinebook.exception.ResourceNotFoundException;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

@Service
public class CityService {

    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public City createCity(City city) {
        return cityRepository.save(city);
    }

    public List<City> getAllCities() {
        return cityRepository.findAll();
    }

    public City getCityById(Long id) {
        return cityRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("City not found with id: " + id));
    }
}