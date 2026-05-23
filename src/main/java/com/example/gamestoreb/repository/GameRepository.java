package com.example.gamestoreb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gamestoreb.entity.Game;

public interface GameRepository extends JpaRepository<Game, Integer> {

}