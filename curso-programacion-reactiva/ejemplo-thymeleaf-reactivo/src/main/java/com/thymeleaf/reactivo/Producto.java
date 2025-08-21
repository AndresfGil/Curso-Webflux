package com.thymeleaf.reactivo;

public class Producto {

    private Integer numero;
    private String concepto;
    private Integer importe;

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public Integer getImporte() {
        return importe;
    }

    public void setImporte(Integer importe) {
        this.importe = importe;
    }

    public Producto(Integer numero, String concepto, Integer importe) {
        this.numero = numero;
        this.concepto = concepto;
        this.importe = importe;
    }

    public Producto() {

    }
}
