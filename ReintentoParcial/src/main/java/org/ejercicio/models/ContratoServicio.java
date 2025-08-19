package org.ejercicio.models;

import jakarta.persistence.*;
import org.ejercicio.enums.Estados;
import org.ejercicio.enums.TiposServicio;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "contrato_servicio")
public class ContratoServicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contrato")
    private long idContrato;

    @Column(name = "nombre_cliente")
    private String nombreCliente;

    @Column(name = "tipo_servicio")
    @Enumerated(EnumType.STRING)
    private TiposServicio tipoServicio;

    @Column(name = "tarifa_mensual")
    private BigDecimal tarifaMensual;

    @Column(name = "fecha_inicio")
    private LocalDateTime fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDateTime fenchaFin;

    @Column(name = "estado")
    @Enumerated(EnumType.STRING)
    private Estados estado;

    @OneToMany(mappedBy = "contratoServicio")
    private List<PagoServicio> pagos;

    public ContratoServicio(String nombreCliente, TiposServicio tipoServicio, BigDecimal tarifaMensual, LocalDateTime fechaInicio, LocalDateTime fenchaFin, Estados estado) {
        this.nombreCliente = nombreCliente;
        this.tipoServicio = tipoServicio;
        this.tarifaMensual = tarifaMensual;
        this.fechaInicio = fechaInicio;
        this.fenchaFin = fenchaFin;
        this.estado = estado;
    }

    public ContratoServicio(){}

    public long getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(long idContrato) {
        this.idContrato = idContrato;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public TiposServicio getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(TiposServicio tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public BigDecimal getTarifaMensual() {
        return tarifaMensual;
    }

    public void setTarifaMensual(BigDecimal tarifaMensual) {
        this.tarifaMensual = tarifaMensual;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFenchaFin() {
        return fenchaFin;
    }

    public void setFenchaFin(LocalDateTime fenchaFin) {
        this.fenchaFin = fenchaFin;
    }

    public Estados getEstado() {
        return estado;
    }

    public void setEstado(Estados estado) {
        this.estado = estado;
    }

    public List<PagoServicio> getPagos() {
        return pagos;
    }

    public void setPagos(List<PagoServicio> pagos) {
        this.pagos = pagos;
    }
}
