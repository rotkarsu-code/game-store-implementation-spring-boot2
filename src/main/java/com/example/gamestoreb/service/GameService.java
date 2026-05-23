package com.example.gamestoreb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.gamestoreb.entity.Game;
import com.example.gamestoreb.repository.GameRepository;

@Service
public class GameService {

    @Autowired 
    private GameRepository repository;

    public Game addGame(Game game) {
        return repository.save(game);
    }

    public List<Game> getAllGames() {
        return repository.findAll();
    }

    public void deleteGame(int id) {
        repository.deleteById(id);
    }

}



