package com.climalert.climalert.model;

import java.time.LocalDateTime;



public class Clima {

    private double temperatura;
    private int humedad;
    private LocalDateTime fechaRegistro;

    public Clima(){}
    public Clima(double temperatura, int humedad, LocalDateTime fechaRegistro) {
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.fechaRegistro = fechaRegistro;
    }
    public double getTemperatura() {
        return temperatura;
    }
    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public int getHumedad() {
        return humedad;
    }
    public void setHumedad(int humedad) {
        this.humedad = humedad;
    }
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Clima{" +
                "temperatura=" + temperatura + "°C" +
                ", humedad=" + humedad + "%" +
                ", fechaRegistro=" + fechaRegistro +
                '}';
    }



}
