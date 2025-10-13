package com.gamestore.gamestoreApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gamestore.gamestoreApi.entities.TipoDescuento;

@Repository
public interface TipoDescuentoRepository extends JpaRepository<TipoDescuento, Integer> {
    
}
