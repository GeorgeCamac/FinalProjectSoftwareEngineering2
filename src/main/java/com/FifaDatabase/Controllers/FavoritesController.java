package com.FifaDatabase.Controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.FifaDatabase.Player.Player;
import com.FifaDatabase.Service.UserFavoritesService;

@RestController
@RequestMapping("/favorites")
public class FavoritesController {

    @Autowired
    private UserFavoritesService userService;

    @PostMapping("/add")
    public ResponseEntity<?> addFavorite(@RequestParam Long userId, @RequestParam Long playerId) {
        userService.addFavorite(userId, playerId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/remove")
    public ResponseEntity<?> removeFavorite(@RequestParam Long userId, @RequestParam Long playerId) {
        userService.removeFavorite(userId, playerId);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public List<Player> getFavorites(@RequestParam Long userId) {
        return userService.getFavorites(userId);
    }
}
