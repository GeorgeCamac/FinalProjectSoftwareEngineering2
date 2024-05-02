package com.FifaDatabase.Service;
import org.springframework.stereotype.Service;

import com.FifaDatabase.Player.Player;

import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class PlayerService {
    private static final Logger logger = LoggerFactory.getLogger(PlayerService.class);
    private final JdbcTemplate jdbcTemplate;

    public PlayerService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @SuppressWarnings("deprecation")
    public List<Player> searchPlayersByName(String name) {
        String sql = "SELECT *, MATCH(full_name) AGAINST (?) AS relevance FROM players WHERE MATCH(full_name) AGAINST (?) ORDER BY relevance DESC LIMIT 20";
        return jdbcTemplate.query(
            sql,
            new Object[]{name, name}, 
            (rs, rowNum) -> new Player(
                rs.getLong("id"),
                rs.getString("full_name"),
                rs.getString("team"),
                rs.getString("position"),
                rs.getInt("rating")
            )
        );
    }
    public List<Player> getFirst20Players() {
        List<Player> players = jdbcTemplate.query(
            "SELECT * FROM players ORDER BY id ASC LIMIT 20",
            (rs, rowNum) -> new Player(
                rs.getInt("id"),
                rs.getString("full_name"),
                rs.getString("team"),
                rs.getString("position"),
                rs.getInt("rating")
            ));
        logger.info("Fetched {} players", players.size());
        return players;
    }
    
}