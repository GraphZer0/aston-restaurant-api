package com.example.restaurantapi.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "votes")
public class Vote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "restaurant_id", nullable = false)
    @JsonIgnore
    private Restaurant restaurant;

    @Column(nullable = false)
    private Integer rating;

    private String comment;

    public Vote() {}

    public Vote(Long id, Restaurant restaurant, Integer rating, String comment) {
        this.id = id;
        this.restaurant = restaurant;
        this.rating = rating;
        this.comment = comment;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public Restaurant getRestaurant() {return restaurant;}
    public void setRestaurant(Restaurant restaurant) {this.restaurant = restaurant;}
    public Integer getRating() {return rating;}
    public void setRating(Integer rating) {this.rating = rating;}
    public String getComment() {return comment;}
    public void setComment(String comment) {this.comment = comment;}


}
