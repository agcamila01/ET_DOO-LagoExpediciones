package com.et.lagoexpediciones.model;

public class Kayak extends EquipoOutdoor {
    public static final int RECARGO_PLAZA_ADICIONAL = 3000;
    public static final int MIN_PLAZAS = 1;
    public static final int MAX_PLAZAS = 3;
    public static final int MIN_CAPACIDAD_KG = 50;
    public static final int MAX_CAPACIDAD_KG = 250;
    private int cantidadPlazas;
    private int capacidadMaxima;

    public Kayak(int id, String codigo, String marca, String modelo, String estado, String condicion, int diasArriendo, int tarifaDiaria, int cantidadPlazas, int capacidadMaxima) {
        super(id, codigo, marca, modelo, estado, condicion, diasArriendo, tarifaDiaria);
        setCantidadPlazas(cantidadPlazas);
        setCapacidadMaxima(capacidadMaxima);
    }

    public Kayak(String marca, String modelo, String estado, String condicion, int diasArriendo, int tarifaDiaria, int cantidadPlazas, int capacidadMaxima) {
        super(marca, modelo, estado, condicion, diasArriendo, tarifaDiaria);
        setCantidadPlazas(cantidadPlazas);
        setCapacidadMaxima(capacidadMaxima);
    }

    @Override
    public String getTipoEquipo() {
        return "Kayak";
    }

    private int recargoPlazas() {
        return RECARGO_PLAZA_ADICIONAL * (cantidadPlazas - 1);
    }

    @Override
    public int calcularCostoArriendo() {
        return this.getDiasArriendo() * (this.getTarifaDiaria() + recargoPlazas());
    }

    @Override
    public String getCaracteristicas() {
        return cantidadPlazas + (cantidadPlazas == 1 ? " plaza" : " plazas") + " \u00B7 máx. " + capacidadMaxima + " kg";
    }
    
    @Override
    public String generarDetalleCobro() {
        return super.generarDetalleCobro() + "Cantidad de plazas: " + cantidadPlazas + "\n" + "Capacidad máxima: " + capacidadMaxima + " kg\n" + "Recargo por plaza adicional por día: "
        + formatearMonto(RECARGO_PLAZA_ADICIONAL) + " x " + (cantidadPlazas - 1) + " = " + formatearMonto(recargoPlazas()) + "\n" + "Cálculo: " + getDiasArriendo() + " días x (" + formatearMonto(getTarifaDiaria()) 
        + " + " + formatearMonto(recargoPlazas()) + ")\n" + lineaTotal();
    }
    
    public int getCantidadPlazas() {
        return cantidadPlazas;
    }

    public void setCantidadPlazas(int cantidadPlazas) {
        if (cantidadPlazas < MIN_PLAZAS || cantidadPlazas > MAX_PLAZAS) {
            throw new IllegalArgumentException("La cantidad de plazas debe estar entre " + MIN_PLAZAS + " y " + MAX_PLAZAS + ".");
        }
        this.cantidadPlazas = cantidadPlazas;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        if (capacidadMaxima < MIN_CAPACIDAD_KG || capacidadMaxima > MAX_CAPACIDAD_KG) {
            throw new IllegalArgumentException("La capacidad máxima debe estar entre " + MIN_CAPACIDAD_KG + " y " + MAX_CAPACIDAD_KG + " kg.");
        }
        this.capacidadMaxima = capacidadMaxima;
    }
}
