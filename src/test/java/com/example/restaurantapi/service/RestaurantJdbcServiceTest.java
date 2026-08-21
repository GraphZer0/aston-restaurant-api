package com.example.restaurantapi.service;

import com.example.restaurantapi.model.City;
import com.example.restaurantapi.model.Restaurant;
import com.example.restaurantapi.repository.RestaurantJdbcRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RestaurantJdbcServiceTest {

    @Mock
    private RestaurantJdbcRepository restaurantJdbcRepository;
    @Mock
    private CityService cityService;
    @Mock
    private RestaurantService restaurantService;

    @InjectMocks
    private RestaurantJdbcService restaurantJdbcService;

    @Test
    void addVote_shouldThrow_whenRatingOutOfRange() {
        assertThrows(IllegalArgumentException.class,
                () -> restaurantJdbcService.addVote(1L, 7, "too high"));

        verifyNoInteractions(restaurantJdbcRepository);
    }

    @Test
    void addVote_shouldInsertVoteAndRecalculateRating_whenValid() {
        Restaurant restaurant = new Restaurant("Test Cafe", new City("Moscow"));
        when(restaurantService.findById(1L)).thenReturn(restaurant);
        when(restaurantJdbcRepository.calculateAverageRating(1L)).thenReturn(4.5);

        restaurantJdbcService.addVote(1L, 5, "Great!");

        verify(restaurantJdbcRepository).insertVote(1L, 5, "Great!");
        verify(restaurantJdbcRepository).calculateAverageRating(1L);
        verify(restaurantJdbcRepository).updateAverageRating(1L, 4.5);
    }
}