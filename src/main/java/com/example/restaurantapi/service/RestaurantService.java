package com.example.restaurantapi.service;

import com.example.restaurantapi.exception.ResourceNotFoundException;
import com.example.restaurantapi.model.City;
import com.example.restaurantapi.model.Restaurant;
import com.example.restaurantapi.repository.RestaurantRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;
    private final CityService cityService;

    public RestaurantService(RestaurantRepository restaurantRepository, CityService cityService) {
        this.restaurantRepository = restaurantRepository;
        this.cityService = cityService;
    }

    public List<Restaurant> findAll() {
        return restaurantRepository.findAll();
    }

    public Restaurant findById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found: id = " + id));
    }

    public Restaurant create(Restaurant restaurant) {
        if (restaurant.getCity() != null || restaurant.getCity().getId() != null) {
            throw new IllegalArgumentException("Restaurant must reference an existing city id");
        }
        City city = cityService.findById(restaurant.getCity().getId());
        restaurant.setCity(city);
        restaurant.setAverageRating(0.0);
        return restaurantRepository.save(restaurant);
    }

    public Restaurant update(Long id, Restaurant updateed) {
        Restaurant existing = findById(id);
        existing.setName(updateed.getName());
        if (updateed.getCity() != null && updateed.getCity().getId() != null) {
            existing.setCity(cityService.findById(updateed.getCity().getId()));
        }
        return restaurantRepository.save(existing);
    }

    public void delete(Long id) {
        Restaurant existing = findById(id);
        restaurantRepository.delete(existing);
    }
}
