package com.uisrael.ProyectoImagenEstutio.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
public class Pedido implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;

    // tipo como String (COPIAS, DISENIO, IMPRESION, ANILLADO)
    private String tipo;

    // cantidad (min 1)
    private Integer cantidad;

    // Relación con Cliente (asegúrate de tener la entidad Cliente en el paquete correcto)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    // Fecha de creación automática (puedes setearla desde el controlador)
    private LocalDateTime creadoEn;

    // Fecha de entrega (date)
    private LocalDate fechaEntrega;

    // Observaciones
    @Column(length = 2000)
    private String observacionesPedido;

    // Campos añadidos para las opciones del formulario
    private String tamanoPapel;       // A4, A3, OFICIO, CARTA...
    private String tipoImpresion;    // UNA_CARA, DOBLE_CARA...
    private String tipoAnillado;     // NO_APLICA, PLASTICO, METALICO...
    private String color;            // BN, COLOR

    // --- Constructores, getters y setters ---

    public Pedido() {
        // constructor vacío para JPA
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDateTime getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(LocalDateTime creadoEn) {
        this.creadoEn = creadoEn;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getObservacionesPedido() {
        return observacionesPedido;
    }

    public void setObservacionesPedido(String observacionesPedido) {
        this.observacionesPedido = observacionesPedido;
    }

    public String getTamanoPapel() {
        return tamanoPapel;
    }

    public void setTamanoPapel(String tamanoPapel) {
        this.tamanoPapel = tamanoPapel;
    }

    public String getTipoImpresion() {
        return tipoImpresion;
    }

    public void setTipoImpresion(String tipoImpresion) {
        this.tipoImpresion = tipoImpresion;
    }

    public String getTipoAnillado() {
        return tipoAnillado;
    }

    public void setTipoAnillado(String tipoAnillado) {
        this.tipoAnillado = tipoAnillado;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // toString, equals, hashCode (opcionales)
}
