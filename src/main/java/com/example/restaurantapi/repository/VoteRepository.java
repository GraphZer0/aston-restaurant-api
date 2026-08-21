package com.example.restaurantapi.repository;

import com.example.restaurantapi.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    List<Vote> findByRestaurantId(Long restaurantId);
}