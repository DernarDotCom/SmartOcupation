/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartocupation;

import java.sql.Date;

/**
 *
 * @author javie
 */
public class TablaViviendaAlquiler {
    
    private int codRef ;
    private int numExp ;
    private java.sql.Date fechaEnt ;
    private java.sql.Date tiempoEst;
    private String estadoCobro ;
    private String nombrecliente;
    private String dniCliente ;
    private int tlfCliente ;
    private double facturacion ;

    public TablaViviendaAlquiler(int codRef, int numExp, Date fechaEnt, Date tiempoEst, String estadoCobro, String nombrecliente, String dniCliente, int tlfCliente, double facturacion) {
        this.codRef = codRef;
        this.numExp = numExp;
        this.fechaEnt = fechaEnt;
        this.tiempoEst = tiempoEst;
        this.estadoCobro = estadoCobro;
        this.nombrecliente = nombrecliente;
        this.dniCliente = dniCliente;
        this.tlfCliente = tlfCliente;
        this.facturacion = facturacion;
    }

    public int getCodRef() {
        return codRef;
    }

    public void setCodRef(int codRef) {
        this.codRef = codRef;
    }

    public int getNumExp() {
        return numExp;
    }

    public void setNumExp(int numExp) {
        this.numExp = numExp;
    }

    public Date getFechaEnt() {
        return fechaEnt;
    }

    public void setFechaEnt(Date fechaEnt) {
        this.fechaEnt = fechaEnt;
    }

    public Date getTiempoEst() {
        return tiempoEst;
    }

    public void setTiempoEst(Date tiempoEst) {
        this.tiempoEst = tiempoEst;
    }

    public String getEstadoCobro() {
        return estadoCobro;
    }

    public void setEstadoCobro(String estadoCobro) {
        this.estadoCobro = estadoCobro;
    }

    public String getNombrecliente() {
        return nombrecliente;
    }

    public void setNombrecliente(String nombrecliente) {
        this.nombrecliente = nombrecliente;
    }

    public String getDniCliente() {
        return dniCliente;
    }

    public void setDniCliente(String dniCliente) {
        this.dniCliente = dniCliente;
    }

    public int getTlfCliente() {
        return tlfCliente;
    }

    public void setTlfCliente(int tlfCliente) {
        this.tlfCliente = tlfCliente;
    }

    public double getFacturacion() {
        return facturacion;
    }

    public void setFacturacion(double facturacion) {
        this.facturacion = facturacion;
    }

    @Override
    public String toString() {
        return "TablaViviendaAlquiler{" + "codRef=" + codRef + ", numExp=" + numExp + ", fechaEnt=" + fechaEnt + ", tiempoEst=" + tiempoEst + ", estadoCobro=" + estadoCobro + ", nombrecliente=" + nombrecliente + ", dniCliente=" + dniCliente + ", tlfCliente=" + tlfCliente + ", facturacion=" + facturacion + '}';
    }

    
   }
