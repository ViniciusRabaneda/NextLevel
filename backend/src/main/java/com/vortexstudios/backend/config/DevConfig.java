package com.vortexstudios.backend.config;

import java.util.Date;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.vortexstudios.backend.entities.Game;
import com.vortexstudios.backend.entities.MinimumRequirements;
import com.vortexstudios.backend.repositories.GameRepository;

@Configuration
@Profile("dev")
public class DevConfig implements CommandLineRunner{

    private final GameRepository gameRepository ;

    public DevConfig(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }



    @Override
    public void run(String... args) throws Exception {

         MinimumRequirements requirements1 = new MinimumRequirements(
                "Windows 10 64-bit",
                "Intel Core i7-6700 or AMD Ryzen 5 1600",
                "12 GB RAM",
                "NVIDIA GeForce GTX 1060 6GB or AMD Radeon RX 580 8GB",
                "DirectX 12",
                "70 GB SSD",
                "SSD required. Performance may vary depending on system configuration.");

        Game game1 = new Game(
                null,
                "Cyberpunk 2077",
                "An open-world RPG set in Night City, a futuristic metropolis dominated by technology and megacorporations.",
                199.90,
                "English",
                "CD Projekt Red",
                "CD Projekt",
                new Date(2020 - 1900, 11, 10),
                requirements1,
                25.0);

    }

}
