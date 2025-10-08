package com.gamestore.gamestoreApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gamestore.gamestoreApi.entities.VideoJuego;

@Repository
public interface VideoJuegoRepository extends JpaRepository<VideoJuego, Integer> {
    
}
