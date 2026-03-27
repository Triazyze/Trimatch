package fr.trimatch.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.trimatch.backend.model.game.*;

public interface GameRepository extends JpaRepository<Game, Integer> {
    
}
