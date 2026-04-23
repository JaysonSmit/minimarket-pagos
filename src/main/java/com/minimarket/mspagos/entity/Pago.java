package com.minimarket.mspagos.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagos")
@Data               // Esto crea Getters, Setters, toString y Equals automáticamente
@NoArgsConstructor  // Crea el constructor vacío obligatorio para JPA
@AllArgsConstructor // Crea un constructor con todos los campos
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal monto;
    private String metodoPago;
    private String estado;
    private LocalDateTime fechaPago;

    @PrePersist
    public void prePersist() {
        this.fechaPago = LocalDateTime.now();
        if(this.estado == null) {
            this.estado = "COMPLETADO";
        }
    }
}