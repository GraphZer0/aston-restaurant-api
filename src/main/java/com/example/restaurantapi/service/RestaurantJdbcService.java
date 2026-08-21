package com.example.restaurantapi.service;

import com.example.restaurantapi.repository.RestaurantJdbcRepository;
import com.example.restaurantapi.repository.RestaurantJdbcRepository.RestaurantView;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantJdbcService {

    private final RestaurantJdbcRepository restaurantJdbcRepository;
    private final CityService cityService;
    private final RestaurantService restaurantService;

    public RestaurantJdbcService(RestaurantJdbcRepository restaurantJdbcRepository,
                                 CityService cityService,
                                 RestaurantService restaurantService) {
        this.restaurantJdbcRepository = restaurantJdbcRepository;
        this.cityService = cityService;
        this.restaurantService = restaurantService;
    }

    public List<RestaurantView> findByCitySortedByRating(String cityName) {
        cityService.findByName(cityName); // бросит ResourceNotFoundException, если города нет
        return restaurantJdbcRepository.findByCityNameOrderByRatingDesc(cityName);
    }

    public void addVote(Long restaurantId, Integer rating, String comment) {
        if (rating == null || rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 0 and 5");
        }
        restaurantService.findById(restaurantId); // проверка, что ресторан существует

        restaurantJdbcRepository.insertVote(restaurantId, rating, comment);
        double newAverage = restaurantJdbcRepository.calculateAverageRating(restaurantId);
        restaurantJdbcRepository.updateAverageRating(restaurantId, newAverage);
    }
}