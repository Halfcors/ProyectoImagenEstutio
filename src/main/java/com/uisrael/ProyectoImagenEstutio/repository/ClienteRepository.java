package com.uisrael.ProyectoImagenEstutio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uisrael.ProyectoImagenEstutio.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByCorreo(String correo);

    boolean existsByTelefono(String telefono);

    // útiles para comprobaciones al editar
    Cliente findByCorreo(String correo);

    Cliente findByTelefono(String telefono);

    // 🔹 NUEVO: para borrado lógico (solo clientes activos)
    List<Cliente> findByActivoTrue();
}