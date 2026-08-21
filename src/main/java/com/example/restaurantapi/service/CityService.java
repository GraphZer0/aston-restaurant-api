package com.example.restaurantapi.service;

import com.example.restaurantapi.exception.ResourceNotFoundException;
import com.example.restaurantapi.model.City;
import com.example.restaurantapi.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityService {

    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public List<City> findAll() {
        return cityRepository.findAll();
    }

    public City findById(Long id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("City not found: id = " + id));
    }

    public City findByName(String name) {
        return cityRepository.findByNameIgnoreCase(name)
                .orElseThrow(() -> new ResourceNotFoundException("City not found: " + name));
    }

    public City update(Long id, City city) {
        City existing = findById(id);
        existing.setName(city.getName());
        return cityRepository.save(existing);
    }
    public void delete(Long id) {
        City existing = findById(id);
        cityRepository.delete(existing);
    }

    public City create(City city) {
        return cityRepository.save(city);
    }
}
