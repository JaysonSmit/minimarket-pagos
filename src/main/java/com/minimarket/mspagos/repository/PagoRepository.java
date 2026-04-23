package com.minimarket.mspagos.repository;

import com.minimarket.mspagos.entity.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
    // Aquí ya tenemos todos los métodos: save, findAll, findById, etc.
}