package com.barfoot.barfoot.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="pedidos")

public class Pedido {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )

    @Column(name="id_pedido")
    private Integer idPedido;

    private LocalDateTime fecha;

    private Double total;
    
    private String estado;

        public String getEstado() {
        return estado;
    }

        public void setEstado(String estado) {
        this.estado = estado;
}

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

@ManyToOne
@JoinColumn(name="id_usuario")
private Usuario usuario;

public Usuario getUsuario() {
    return usuario;
}

public void setUsuario(
        Usuario usuario
) {
    this.usuario = usuario;
}

}