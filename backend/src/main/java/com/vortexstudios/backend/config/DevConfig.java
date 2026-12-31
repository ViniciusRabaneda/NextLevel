package com.vortexstudios.backend.config;

import java.util.Arrays;
import java.util.Date;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.vortexstudios.backend.entities.Game;
import com.vortexstudios.backend.entities.MinimumRequirements;
import com.vortexstudios.backend.repositories.GameRepository;

@Configuration
@Profile("dev")
public class DevConfig implements CommandLineRunner {

    private final GameRepository gameRepository;

    public DevConfig(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        MinimumRequirements requirements1 = new MinimumRequirements(
                "Windows 10 64-bit",
                "Intel Core i5-8400 or AMD Ryzen 5 2600",
                "16 GB RAM",
                "NVIDIA GeForce GTX 1060 or AMD Radeon RX 580",
                "DirectX 12",
                "100 GB SSD",
                "SSD recommended for faster loading times.");

        Game game1 = new Game(
                null,
                "Red Dead Redemption 2",
                "An open-world action-adventure game following Arthur Morgan and the Van der Linde gang in the American Wild West.",
                199.90,
                "English",
                "Rockstar Studios",
                "Rockstar Games",
                new Date(2019 - 1900, 11, 5),
                requirements1,
                20.0);

        MinimumRequirements requirements2 = new MinimumRequirements(
                "Windows 10 64-bit",
                "Intel Core i5-3570K or AMD FX-8310",
                "8 GB RAM",
                "NVIDIA GeForce GTX 780 or AMD Radeon RX 470",
                "DirectX 12",
                "70 GB HDD",
                "SSD recommended for better performance.");

        Game game2 = new Game(
                null,
                "The Witcher 3: Wild Hunt",
                "An open-world action RPG following Geralt of Rivia on his journey through a war-torn fantasy world.",
                129.90,
                "English",
                "CD Projekt Red",
                "CD Projekt",
                new Date(2015 - 1900, 4, 19),
                requirements2,
                30.0);

        MinimumRequirements requirements3 = new MinimumRequirements(
                "Windows 10 64-bit",
                "Intel Core i5-6600 or AMD Ryzen 5 1600",
                "16 GB RAM",
                "NVIDIA GeForce GTX 970 or AMD Radeon RX 570",
                "DirectX 12",
                "100 GB SSD",
                "SSD strongly recommended for smoother gameplay.");

        Game game3 = new Game(
                null,
                "Elden Ring",
                "An action RPG set in the Lands Between, where players explore a vast world filled with dangerous enemies and challenging bosses.",
                249.90,
                "English",
                "FromSoftware",
                "Bandai Namco Entertainment",
                new Date(2022 - 1900, 1, 25),
                requirements3,
                15.0);

        gameRepository.saveAll(Arrays.asList(game1, game2, game3));
    }

}
