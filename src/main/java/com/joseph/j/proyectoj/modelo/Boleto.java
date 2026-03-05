package com.joseph.j.proyectoj.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Boleto {

    @Id
    private String cod;
    private String ciudO;
    private String ciudD;
    private String fechaViaje;
    private String hpartida;
    private String hllegada;
    private String codAsiento;
    private String pre;

    public Boleto() {
    }

    public Boleto(String cod, String ciudO, String ciudD, String fechaViaje, String hpartida, String hllegada, String codAsiento, String pre) {
        this.cod = cod;
        this.ciudO = ciudO;
        this.ciudD = ciudD;
        this.fechaViaje = fechaViaje;
        this.hpartida = hpartida;
        this.hllegada = hllegada;
        this.codAsiento = codAsiento;
        this.pre = pre;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getCiudO() {
        return ciudO;
    }

    public void setCiudO(String ciudO) {
        this.ciudO = ciudO;
    }

    public String getCiudD() {
        return ciudD;
    }

    public void setCiudD(String ciudD) {
        this.ciudD = ciudD;
    }

    public String getFechaViaje() {
        return fechaViaje;
    }

    public void setFechaViaje(String fechaViaje) {
        this.fechaViaje = fechaViaje;
    }

    public String getHpartida() {
        return hpartida;
    }

    public void setHpartida(String hpartida) {
        this.hpartida = hpartida;
    }

    public String getHllegada() {
        return hllegada;
    }

    public void setHllegada(String hllegada) {
        this.hllegada = hllegada;
    }

    public String getCodAsiento() {
        return codAsiento;
    }

    public void setCodAsiento(String codAsiento) {
        this.codAsiento = codAsiento;
    }

    public String getPre() {
        return pre;
    }

    public void setPre(String pre) {
        this.pre = pre;
    }


}
