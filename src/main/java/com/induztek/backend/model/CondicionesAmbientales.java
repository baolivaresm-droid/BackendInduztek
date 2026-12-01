package com.induztek.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Foto de las condiciones ambientales al momento de la medicion.
 * Se guarda tanto en la medicion como en el informe para conservar trazabilidad.
 */
@Embeddable
public class CondicionesAmbientales {

    @Column(name = "temperatura")
    private Double temperatura;

    @Column(name = "humedad")
    private Double humedad;

    @Column(name = "punto_rocio")
    private Double puntoRocio;

    @Column(name = "presion_superficial")
    private Double presionSuperficial;

    @Column(name = "presion_nivel_mar")
    private Double presionNivelMar;

    @Column(name = "viento")
    private Double viento;

    @Column(name = "altitud")
    private Double altitud;

    @Column(name = "codigo_clima")
    private Integer codigoClima;

    @Column(name = "fecha_consulta")
    private String fechaConsulta;

    @Column(name = "fuente")
    private String fuente;

    public CondicionesAmbientales() {
    }

    public Double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(Double temperatura) {
        this.temperatura = temperatura;
    }

    public Double getHumedad() {
        return humedad;
    }

    public void setHumedad(Double humedad) {
        this.humedad = humedad;
    }

    public Double getPuntoRocio() {
        return puntoRocio;
    }

    public void setPuntoRocio(Double puntoRocio) {
        this.puntoRocio = puntoRocio;
    }

    public Double getPresionSuperficial() {
        return presionSuperficial;
    }

    public void setPresionSuperficial(Double presionSuperficial) {
        this.presionSuperficial = presionSuperficial;
    }

    public Double getPresionNivelMar() {
        return presionNivelMar;
    }

    public void setPresionNivelMar(Double presionNivelMar) {
        this.presionNivelMar = presionNivelMar;
    }

    public Double getViento() {
        return viento;
    }

    public void setViento(Double viento) {
        this.viento = viento;
    }

    public Double getAltitud() {
        return altitud;
    }

    public void setAltitud(Double altitud) {
        this.altitud = altitud;
    }

    public Integer getCodigoClima() {
        return codigoClima;
    }

    public void setCodigoClima(Integer codigoClima) {
        this.codigoClima = codigoClima;
    }

    public String getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(String fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }
}
