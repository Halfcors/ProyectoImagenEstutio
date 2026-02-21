package com.uisrael.ProyectoImagenEstutio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.ProyectoImagenEstutio.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
