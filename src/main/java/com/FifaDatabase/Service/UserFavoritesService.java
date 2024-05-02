package com.FifaDatabase.Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.FifaDatabase.Player.Player;

@Service
public class UserFavoritesService {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void addFavorite(Long userId, Long playerId) {
        String sql = "INSERT INTO favorites (user_id, player_id) VALUES (?, ?) ON DUPLICATE KEY UPDATE id=id";
        jdbcTemplate.update(sql, userId, playerId);
    }

    public void removeFavorite(Long userId, Long playerId) {
        String sql = "DELETE FROM favorites WHERE user_id = ? AND player_id = ?";
        jdbcTemplate.update(sql, userId, playerId);
    }

    @SuppressWarnings("deprecation")
    public List<Player> getFavorites(Long userId) {
        String sql = "SELECT p.* FROM players p JOIN favorites f ON p.id = f.player_id WHERE f.user_id = ?";
        return jdbcTemplate.query(sql, new Object[]{userId}, (rs, rowNum) ->
            new Player(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("team"),
                rs.getString("position"),
                rs.getInt("rating")
            ));
    }
}