package com.tecnm.merida.gym_management_backend.persistence.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "memberships")
public class Membresia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idMembresia;

    @Column(name = "member_id")
    private Integer idMiembro;

    @Column(name = "start_date")
    private LocalDateTime fechaInicio;

    @Column(name = "end_date")
    private LocalDateTime fechaFin;

    @Column(name = "payment_method")
    private String medioPago;

    @Column(name = "notes")
    private String notas;

    @Column(name = "status")
    private String estado;


    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "membership_id", nullable = false)
    private List<MembresiaDetalle> detalles;


    public Integer getIdMembresia() {
        return idMembresia;
    }

    public void setIdMembresia(Integer idMembresia) {
        this.idMembresia = idMembresia;
    }

    public Integer getIdMiembro() {
        return idMiembro;
    }

    public void setIdMiembro(Integer idMiembro) {
        this.idMiembro = idMiembro;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getMedioPago() {
        return medioPago;
    }

    public void setMedioPago(String medioPago) {
        this.medioPago = medioPago;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<MembresiaDetalle> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<MembresiaDetalle> detalles) {
        this.detalles = detalles;
    }
}