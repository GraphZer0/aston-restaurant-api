package com.example.restaurantapi.controller;

import com.example.restaurantapi.exception.ResourceNotFoundException;
import com.example.restaurantapi.model.Vote;
import com.example.restaurantapi.repository.VoteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class VoteController {

    private final VoteRepository voteRepository;

    public VoteController(VoteRepository voteRepository) {
        this.voteRepository = voteRepository;
    }

    @GetMapping("/restaurants/{restaurantId}/votes")
    public List<Vote> getVotesForRestaurant(@PathVariable Long restaurantId) {
        return voteRepository.findByRestaurantId(restaurantId);
    }

    @DeleteMapping("/votes/{voteId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVote(@PathVariable Long voteId) {
        if (!voteRepository.existsById(voteId)) {
            throw new ResourceNotFoundException("Vote not found: id=" + voteId);
        }
        voteRepository.deleteById(voteId);
    }
}