package com.example.restaurantapi.controller;

import com.example.restaurantapi.dto.VoteRequest;
import com.example.restaurantapi.model.Restaurant;
import com.example.restaurantapi.repository.RestaurantJdbcRepository.RestaurantView;
import com.example.restaurantapi.service.RestaurantJdbcService;
import com.example.restaurantapi.service.RestaurantService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final RestaurantJdbcService restaurantJdbcService;

    public RestaurantController(RestaurantService restaurantService,
                                RestaurantJdbcService restaurantJdbcService) {
        this.restaurantService = restaurantService;
        this.restaurantJdbcService = restaurantJdbcService;
    }

    // ---- CRUD через Spring Data JPA ----

    @GetMapping("/restaurants")
    public List<Restaurant> getAll() {
        return restaurantService.findAll();
    }

    @GetMapping("/restaurants/{id}")
    public Restaurant getOne(@PathVariable Long id) {
        return restaurantService.findById(id);
    }

    @PostMapping("/restaurants")
    @ResponseStatus(HttpStatus.CREATED)
    public Restaurant create(@RequestBody Restaurant restaurant) {
        return restaurantService.create(restaurant);
    }

    @PutMapping("/restaurants/{id}")
    public Restaurant update(@PathVariable Long id, @RequestBody Restaurant restaurant) {
        return restaurantService.update(id, restaurant);
    }

    @DeleteMapping("/restaurants/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        restaurantService.delete(id);
    }

    // ---- Обязательные эндпоинты через Spring JDBC ----

    @GetMapping("/cities/{cityName}/restaurants")
    public List<RestaurantView> getByCitySortedByRating(@PathVariable String cityName) {
        return restaurantJdbcService.findByCitySortedByRating(cityName);
    }

    @PostMapping("/restaurants/{id}/votes")
    @ResponseStatus(HttpStatus.CREATED)
    public void addVote(@PathVariable Long id, @RequestBody VoteRequest request) {
        restaurantJdbcService.addVote(id, request.getRating(), request.getComment());
    }
}