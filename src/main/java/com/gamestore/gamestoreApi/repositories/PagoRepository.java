package com.gamestore.gamestoreApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gamestore.gamestoreApi.entities.Pago;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer> {
    
}
