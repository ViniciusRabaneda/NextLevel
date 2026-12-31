package com.vortexstudios.backend.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.vortexstudios.backend.entities.Game;
import com.vortexstudios.backend.repositories.GameRepository;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    };

    public List<Game> findAll() {
        return gameRepository.findAll();
    }

    public Optional<Game> findById(Long id){
        return gameRepository.findById(id);
    }

    public Game save(Game game){
        return gameRepository.save(game);
    }
}
