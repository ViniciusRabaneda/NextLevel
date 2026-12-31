package com.vortexstudios.backend.controller;

import java.util.Date;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vortexstudios.backend.entities.Game;
import com.vortexstudios.backend.entities.MinimumRequirements;

@RestController
@RequestMapping(value = "/games")
public class GameController {

    @GetMapping
    public ResponseEntity<Game> findAll() {

        MinimumRequirements requirements = new MinimumRequirements(
                "Windows 10 64-bit",
                "Intel Core i7-6700 or AMD Ryzen 5 1600",
                "12 GB RAM",
                "NVIDIA GeForce GTX 1060 6GB or AMD Radeon RX 580 8GB",
                "DirectX 12",
                "70 GB SSD",
                "SSD required. Performance may vary depending on system configuration.");

        Game game = new Game(
                1L,
                "Cyberpunk 2077",
                "An open-world RPG set in Night City, a futuristic metropolis dominated by technology and megacorporations.",
                199.90,
                "English",
                "CD Projekt Red",
                "CD Projekt",
                new Date(2020 - 1900, 11, 10),
                requirements,
                25.0);

        return ResponseEntity.ok().body(game);
    }

}
