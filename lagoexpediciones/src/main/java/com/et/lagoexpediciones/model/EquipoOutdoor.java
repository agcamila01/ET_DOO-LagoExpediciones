package com.et.lagoexpediciones.model;

public abstract class EquipoOutdoor implements GeneradorDetalleCobro {
    protected String codigo;
    protected String marca;
    protected String modelo;
    protected String estado;
    protected String condicion;
    protected int diasArriendo;
    protected double tarifaDiaria;
    protected Cliente clienteAsociado;

    public EquipoOutdoor() {}

    public EquipoOutdoor(String codigo, String marca, String modelo, String estado, String condicion, int diasArriendo, double tarifaDiaria, Cliente clienteAsociado) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
        this.condicion = condicion;
        this.diasArriendo = diasArriendo;
        this.tarifaDiaria = tarifaDiaria;
        this.clienteAsociado = clienteAsociado;
    }

    public abstract int calcularCostoArriendo();

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }

    public int getDiasArriendo() {
        return diasArriendo;
    }

    public void setDiasArriendo(int diasArriendo) {
        this.diasArriendo = diasArriendo;
    }

    public double getTarifaDiaria() {
        return tarifaDiaria;
    }

    public void setTarifaDiaria(double tarifaDiaria) {
        this.tarifaDiaria = tarifaDiaria;
    }

    public Cliente getClienteAsociado() {
        return clienteAsociado;
    }

    public void setClienteAsociado(Cliente clienteAsociado) {
        this.clienteAsociado = clienteAsociado;
    }


    
}
