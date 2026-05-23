package com.example.gamestoreb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gamestoreb.entity.Game;
import com.example.gamestoreb.service.GameService;

@RestController
@RequestMapping("/games")
@CrossOrigin("*")
public class GameController {

    @Autowired
    private GameService service;

    @PostMapping
    public Game addGame(@RequestBody Game game) {
        return service.addGame(game);
    }

    @GetMapping
    public List<Game> getAllGames() {
        return service.getAllGames();
    }

    @DeleteMapping("/{id}")
    public String deleteGame(@PathVariable int id) {
    service.deleteGame(id);
    return "Game deleted successfully";
    }
}
