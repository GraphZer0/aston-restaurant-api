package com.example.restaurantapi.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RestaurantJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public RestaurantJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<RestaurantView> ROW_MAPPER = (rs, rowNum) -> new RestaurantView(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getDouble("average_rating")
    );

    public List<RestaurantView> findByCityNameOrderByRatingDesc(String cityName) {
        String sql = "SELECT r.id, r.name, r.average_rating "
                + "FROM restaurants r "
                + "JOIN cities c ON r.city_id = c.id "
                + "WHERE LOWER(c.name) = LOWER(?) "
                + "ORDER BY r.average_rating DESC";
        return jdbcTemplate.query(sql, ROW_MAPPER, cityName);
    }

    public Double calculateAverageRating(Long restaurantId) {
        String sql = "SELECT AVG(rating) FROM votes WHERE restaurant_id = ?";
        Double avg = jdbcTemplate.queryForObject(sql, Double.class, restaurantId);
        return avg == null ? 0.0 : avg;
    }

    public void updateAverageRating(Long restaurantId, double newAverageRating) {
        String sql = "UPDATE restaurants SET average_rating = ? WHERE id = ?";
        jdbcTemplate.update(sql, newAverageRating, restaurantId);
    }

    public void insertVote(Long restaurantId, int rating, String comment) {
        String sql = "INSERT INTO votes (restaurant_id, rating, comment) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, restaurantId, rating, comment);
    }

    public static class RestaurantView {
        private final Long id;
        private final String name;
        private final Double averageRating;

        public RestaurantView(Long id, String name, Double averageRating) {
            this.id = id;
            this.name = name;
            this.averageRating = averageRating;
        }

        public Long getId() { return id; }
        public String getName() { return name; }
        public Double getAverageRating() { return averageRating; }
    }
}