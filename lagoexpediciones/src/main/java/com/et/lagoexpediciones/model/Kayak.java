package com.et.lagoexpediciones.model;

public class Kayak extends EquipoOutdoor {
    private int cantidadPlazas;
    private int capacidadMaximaKg;

    public Kayak() {}

    public Kayak(String codigo, String marca, String modelo, String estado, String condicion, int diasArriendo, double tarifaDiaria, Cliente clienteAsociado, int cantidadPlazas, int capacidadMaximaKg) {
        super(codigo, marca, modelo, estado, condicion, diasArriendo, tarifaDiaria, clienteAsociado);
        this.cantidadPlazas = cantidadPlazas;
        this.capacidadMaximaKg = capacidadMaximaKg;
    }

    @Override
    public int calcularCostoArriendo() {
        return (int) (diasArriendo * (tarifaDiaria + 3000 * (cantidadPlazas - 1)));
    }
    
    @Override
    public String generarDetalleCobro() {
        return codigo + " - Kayak" + marca + " " + modelo + " | Total: $" + calcularCostoArriendo();
    }

    public int getCantidadPlazas() {
        return cantidadPlazas;
    }

    public void setCantidadPlazas(int cantidadPlazas) {
        this.cantidadPlazas = cantidadPlazas;
    }

    public int getCapacidadMaximaKg() {
        return capacidadMaximaKg;
    }

    public void setCapacidadMaximaKg(int capacidadMaximaKg) {
        this.capacidadMaximaKg = capacidadMaximaKg;
    }
}
