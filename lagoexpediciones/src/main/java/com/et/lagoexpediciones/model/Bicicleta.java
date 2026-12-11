package com.et.lagoexpediciones.model;

import java.util.List;

public class Bicicleta extends EquipoOutdoor {
    public static final List<String> TIPOS = List.of("Mountain Bike", "Gravel", "Trekking", "Ruta", "Urbana");
    public static final double MIN_ARO = 1;
    public static final double MAX_ARO = 99.9;
    private String tipoBicicleta;
    private double aro;
    
    public Bicicleta(int id, String codigo, String marca, String modelo, String estado, String condicion, int diasArriendo, int tarifaDiaria, String tipoBicicleta, double aro) {
        super(id, codigo, marca, modelo, estado, condicion, diasArriendo, tarifaDiaria);
        setTipoBicicleta(tipoBicicleta);
        setAro(aro);
    }

    public Bicicleta(String marca, String modelo, String estado, String condicion, int diasArriendo, int tarifaDiaria, String tipoBicicleta, double aro) {
        super(marca, modelo, estado, condicion, diasArriendo, tarifaDiaria);
        setTipoBicicleta(tipoBicicleta);
        setAro(aro);
    }

    @Override
    public String getTipoEquipo() {
        return "Bicicleta";
    }

    private int recargoTipo() {
        if ("Mountain Bike".equals(tipoBicicleta) || "Ruta".equals(tipoBicicleta)) return 4000;
        if ("Gravel".equals(tipoBicicleta) || "Trekking".equals(tipoBicicleta)) return 3000;
        if ("Urbana".equals(tipoBicicleta)) return 1500; 
        return 0;
    }

    @Override
    public int calcularCostoArriendo() {
        return this.getDiasArriendo() * (this.getTarifaDiaria() + recargoTipo());
    }

    @Override
    public String getCaracteristicas() {
        String aroTexto = aro == Math.floor(aro) ? String.valueOf((int) aro) : String.valueOf(aro);
        return tipoBicicleta + " \u00B7 Aro: " + aroTexto;
    }

    @Override
    public String generarDetalleCobro() {
        return super.generarDetalleCobro() + "Tipo Bicicleta: " + tipoBicicleta + "\n" + "Aro: " + aro + "\n" + "Recargo por tipo por día: " + recargoTipo() + "\n"
        + "Cálculo: " + getDiasArriendo() + " días x (" + getTarifaDiaria() + " + " + recargoTipo() + ") \n" + lineaTotal(); 
    }

    public String getTipoBicicleta() {
        return tipoBicicleta;
    }

    public void setTipoBicicleta(String tipoBicicleta) {
        this.tipoBicicleta = tipoBicicleta;
    }

    public double getAro() {
        return aro;
    }

    public void setAro(double aro) {
        this.aro = aro;
    }
}
