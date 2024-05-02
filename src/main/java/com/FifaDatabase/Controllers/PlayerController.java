package com.FifaDatabase.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.FifaDatabase.Player.Player;
import com.FifaDatabase.Service.PlayerService;

import java.util.List;

@Controller
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping("")
    public String showHome(Model model) {
        List<Player> players = playerService.getFirst20Players();
        model.addAttribute("players", players);
        return "index"; 
    }
    @GetMapping("/search")
    public String searchPlayers(@RequestParam String searchQuery, @RequestParam String searchType, Model model) {
        if ("players".equals(searchType)) {
            List<Player> players = playerService.searchPlayersByName(searchQuery);
            model.addAttribute("players", players);
        }
        return "search";
    }
}