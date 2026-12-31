package com.vortexstudios.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vortexstudios.backend.entities.Game;

public interface GameRepository extends JpaRepository<Game, Long> {

}
