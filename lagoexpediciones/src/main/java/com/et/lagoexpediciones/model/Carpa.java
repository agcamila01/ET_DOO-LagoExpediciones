package com.et.lagoexpediciones.model;

public class Carpa extends EquipoOutdoor {
    private int capacidadPersonas;
    private boolean esImpermeable;

    public Carpa() {}

    public Carpa(String codigo, String marca, String modelo, String estado, String condicion, int diasArriendo, double tarifaDiaria, Cliente clienteAsociado, int capacidadPersonas, boolean esImpermeable){
        super(codigo, marca, modelo, estado, condicion, diasArriendo, tarifaDiaria, clienteAsociado);
        this.capacidadPersonas = capacidadPersonas;
        this.esImpermeable = esImpermeable;
    }

    @Override
    public int calcularCostoArriendo() {
        return (int) (diasArriendo * (tarifaDiaria + (esImpermeable ? 2000 : 0)));
    }

    @Override
    public String generarDetalleCobro() {
        return codigo + " - Carpa " + marca + " " + modelo + " | Total: $" + calcularCostoArriendo();
    }
    
    public int getCapaciodadPersonas() {
        return capacidadPersonas;
    }

    public void setCapacidadPersonas(int capacidadPersonas) {
        this.capacidadPersonas = capacidadPersonas;
    }

    public boolean isEsImpermeable() {
        return esImpermeable;
    }

    public void setEsImpermeable(boolean esImpermeable) {
        this.esImpermeable = esImpermeable;
    }
}
