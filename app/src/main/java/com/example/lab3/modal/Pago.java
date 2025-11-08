package com.example.lab3.modal;

import java.io.Serializable;

public class Pago implements Serializable {
    private int idPago;
    private int idContrato;
    private int numeroPago;
    private String fechaPago;
    private double importe;

    public Pago() { }

    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }

    public int getIdContrato() { return idContrato; }
    public void setIdContrato(int idContrato) { this.idContrato = idContrato; }

    public int getNumeroPago() { return numeroPago; }
    public void setNumeroPago(int numeroPago) { this.numeroPago = numeroPago; }

    public String getFechaPago() { return fechaPago; }
    public void setFechaPago(String fechaPago) { this.fechaPago = fechaPago; }

    public double getImporte() { return importe; }
    public void setImporte(double importe) { this.importe = importe; }
}
