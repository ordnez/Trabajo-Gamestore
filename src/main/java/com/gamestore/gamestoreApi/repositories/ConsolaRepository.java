package com.gamestore.gamestoreApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gamestore.gamestoreApi.entities.Consola;

@Repository
public interface ConsolaRepository extends JpaRepository<Consola, Integer> {
}
