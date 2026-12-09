package com.et.lagoexpediciones.model;

public class Bicicleta extends EquipoOutdoor {
    private String tipoBicicleta;
    private double aro;

    public Bicicleta() {}
    
    public Bicicleta(String codigo, String marca, String modelo, String estado, String condicion, int diasArriendo, double tarifaDiaria, Cliente clienteAsociado, String tipoBicicleta, double aro) {
        super(codigo, marca, modelo, estado, condicion, diasArriendo, tarifaDiaria, clienteAsociado);
        this.tipoBicicleta = tipoBicicleta;
        this.aro = aro;
    }

    public double calcularRecargoTipo() {
        if ("Mountain Bike".equals(tipoBicicleta) || "Ruta".equals(tipoBicicleta)) return 4000;
        if ("Gravel".equals(tipoBicicleta) || "Trekking".equals(tipoBicicleta)) return 3000;
        if ("Urbana".equals(tipoBicicleta)) return 1500; 
        return 0;
    }

    @Override
    public int calcularCostoArriendo() {
        return (int) (diasArriendo * (tarifaDiaria + calcularRecargoTipo()));
    }

    @Override
    public String generarDetalleCobro() {
        return codigo + " - Bicicleta" + marca + " " + modelo + " | Total: $" + calcularCostoArriendo();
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
