package com.et.lagoexpediciones.model;

public class Carpa extends EquipoOutdoor {
    public static final int RECARGO_IMPERMEABLE = 2000;
    public static final int MIN_CAPACIDAD = 1;
    public static final int MAX_CAPACIDAD = 10;
    private int capacidadPersonas;
    private boolean esImpermeable;


    public Carpa(int id, String codigo, String marca, String modelo, String estado, String condicion, int diasArriendo, int tarifaDiaria, int capacidadPersonas, boolean esImpermeable){
        super(id, codigo, marca, modelo, estado, condicion, diasArriendo, tarifaDiaria);
        setCapacidadPersonas(capacidadPersonas);
        setEsImpermeable(esImpermeable);
    }

    public Carpa(String marca, String modelo, String estado, String condicion, int diasArriendo, int tarifaDiaria, int capacidadPersonas, boolean esImpermeable) {
        super(marca, modelo, estado, condicion, diasArriendo, tarifaDiaria);
        setCapacidadPersonas(capacidadPersonas);
        setEsImpermeable(esImpermeable);
    } 

    @Override 
    public String getTipoEquipo() {
        return "Carpa";
    }

    @Override
    public int calcularCostoArriendo() {
        return this.getDiasArriendo() * (this.getTarifaDiaria() + recargoImpermeable());
    }

    @Override
    public String getCaracteristicas() {
        return capacidadPersonas + " personas \u00B7 " + (esImpermeable ? "Impermeable" : "No impermeable");
    }

    @Override
    public String generarDetalleCobro() {
        return super.generarDetalleCobro() + "Capacidad: " + capacidadPersonas + " personas(s)\n" + "Impermeable: " + (esImpermeable ? "Si" : "No") + "\n" + "Recargo impermeable por día: " + formatearMonto(recargoImpermeable()) + "\n"
        + "Cálculo: " + getDiasArriendo() + " días x (" + formatearMonto(getTarifaDiaria()) + " + " + formatearMonto(recargoImpermeable()) + ")\n" + lineaTotal();
    }
    
    public int getCapacidadPersonas() {
        return capacidadPersonas;
    }

    public void setCapacidadPersonas(int capacidadPersonas) {
        if (capacidadPersonas < MIN_CAPACIDAD || capacidadPersonas > MAX_CAPACIDAD) {
            throw new IllegalArgumentException("La capacidad debe estar entre " + MIN_CAPACIDAD + " y " + MAX_CAPACIDAD + " personas.");
        }
        this.capacidadPersonas = capacidadPersonas;
    }

    public boolean isEsImpermeable() {
        return esImpermeable;
    }

    public void setEsImpermeable(boolean esImpermeable) {
        this.esImpermeable = esImpermeable;
    }

    private int recargoImpermeable() {
        return esImpermeable ? RECARGO_IMPERMEABLE : 0;
    }
}
