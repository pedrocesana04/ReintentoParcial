package org.ejercicio.models;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pago_servicio")
public class PagoServicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago")
    private long idPago;

    @ManyToOne
    @JoinColumn(name = "id_contrato")
    private ContratoServicio contratoServicio;

    @Column(name = "fecha_pago")
    private LocalDateTime fechaPago;

    @Column(name = "monto", scale = 12, precision = 2)
    private BigDecimal monto;

    public PagoServicio(ContratoServicio contratoServicio, LocalDateTime fechaPago, BigDecimal monto) {
        this.contratoServicio = contratoServicio;
        this.fechaPago = fechaPago;
        this.monto = monto;
    }

    public PagoServicio(){}

    public long getIdPago() {
        return idPago;
    }

    public void setIdPago(long idPago) {
        this.idPago = idPago;
    }

    public ContratoServicio getContratoServicio() {
        return contratoServicio;
    }

    public void setContratoServicio(ContratoServicio contratoServicio) {
        this.contratoServicio = contratoServicio;
    }

    public LocalDateTime getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
}
