package com.example.restaurantapi.service;

import com.example.restaurantapi.exception.ResourceNotFoundException;
import com.example.restaurantapi.model.City;
import com.example.restaurantapi.repository.CityRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CityServiceTest {

    @Mock
    private CityRepository cityRepository;

    @InjectMocks
    private CityService cityService;

    @Test
    void findById_shouldReturnCity_whenExists() {
        City city = new City("Moscow");
        city.setId(1L);
        when(cityRepository.findById(1L)).thenReturn(Optional.of(city));

        City result = cityService.findById(1L);

        assertThat(result.getName()).isEqualTo("Moscow");
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(cityRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> cityService.findById(99L));
    }

    @Test
    void create_shouldSaveCity() {
        City city = new City("Kazan");
        when(cityRepository.save(city)).thenReturn(city);

        City result = cityService.create(city);

        assertThat(result.getName()).isEqualTo("Kazan");
        verify(cityRepository, times(1)).save(city);
    }
}