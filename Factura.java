/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.factura;

/**
 *
 * @author matiasbc
 */
public class Factura {

    /**
     * @return the numeroFactura
     */
    public String getNumeroFactura() {
        return numeroFactura;
    }

    /**
     * @param numeroFactura the numeroFactura to set
     */
    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    /**
     * @return the fecha
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * @return the baseImponible
     */
    public double getBaseImponible() {
        return baseImponible;
    }

    /**
     * @param baseImponible the baseImponible to set
     */
    public void setBaseImponible(double baseImponible) {
        this.baseImponible = baseImponible;
    }

    /**
     * @return the totalConIVA
     */
    public double getTotalConIVA() {
        return totalConIVA;
    }

    /**
     * @param totalConIVA the totalConIVA to set
     */
    public void setTotalConIVA(double totalConIVA) {
        this.totalConIVA = totalConIVA;
    }
    private String numeroFactura;
    private String fecha;
    private double baseImponible;
    private double totalConIVA;
    
    public Factura(String numero, String fecha, double importe) {
        numeroFactura = numero;
        this.fecha = fecha;
        baseImponible = importe;
        totalConIVA = baseImponible * IVA; // IVA del 21%
    }
    
    public void mostrarFactura() {
        System.out.println("Factura Nº: " + getNumeroFactura());
        System.out.println("Fecha: " + getFecha());
        System.out.println("Base Imponible: " + getBaseImponible() + " €");
        System.out.println("Total con IVA: " + getTotalConIVA() + " €");
    }
    
    public void actualizarBase(double nuevoImporte, String nuevaFecha) {
        setBaseImponible(nuevoImporte);
        setTotalConIVA(getBaseImponible() * IVA);
        setFecha(nuevaFecha);
    }
    private static final double IVA = 1.21;
    
    public double getIVA() {
        return getTotalConIVA() - getBaseImponible();
    }
    
}