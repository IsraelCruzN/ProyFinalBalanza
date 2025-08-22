package models;

import java.time.LocalDate;
import java.time.LocalDateTime;


public class Peso extends BaseEntity {
    private LocalDate fechaProduccion; // fecha del lote/producción
    private LocalDateTime fechaHoraPesada; // instante real de pesada
    private int personalId;
    private int especieId;
    private int presentacionId;
    private int tallaId;
    private double pesoKg;


    public LocalDate getFechaProduccion() { return fechaProduccion; }
    public void setFechaProduccion(LocalDate fechaProduccion) { this.fechaProduccion = fechaProduccion; }
    public LocalDateTime getFechaHoraPesada() { return fechaHoraPesada; }
    public void setFechaHoraPesada(LocalDateTime fechaHoraPesada) { this.fechaHoraPesada = fechaHoraPesada; }
    public int getPersonalId() { return personalId; }
    public void setPersonalId(int personalId) { this.personalId = personalId; }
    public int getEspecieId() { return especieId; }
    public void setEspecieId(int especieId) { this.especieId = especieId; }
    public int getPresentacionId() { return presentacionId; }
    public void setPresentacionId(int presentacionId) { this.presentacionId = presentacionId; }
    public int getTallaId() { return tallaId; }
    public void setTallaId(int tallaId) { this.tallaId = tallaId; }
    public double getPesoKg() { return pesoKg; }
    public void setPesoKg(double pesoKg) { this.pesoKg = pesoKg; }
}
