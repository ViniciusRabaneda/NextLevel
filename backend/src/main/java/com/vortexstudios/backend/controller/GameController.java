package com.vortexstudios.backend.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vortexstudios.backend.entities.Game;
import com.vortexstudios.backend.services.GameService;

@RestController
@RequestMapping(value = "/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public ResponseEntity<List<Game>> findAll() {
        List<Game> games = gameService.findAll();
        return ResponseEntity.ok().body(games);
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<Optional<Game>> findById(@PathVariable Long id){
        Optional<Game> game = gameService.findById(id);   
        return ResponseEntity.ok().body(game);
    }

    @PostMapping
    public ResponseEntity<Game> insert(@RequestBody Game game){ 
        game = gameService.save(game);
        return ResponseEntity.ok().body(game);
    }
}
