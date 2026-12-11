package com.et.lagoexpediciones.model;

import java.util.List;

public abstract class EquipoOutdoor implements GeneradorDetalleCobro {
    public static final List<String> ESTADOS = List.of("Disponible", "Arrendado", "En limpieza");
    public static final List<String> CONDICIONES = List.of("Bueno", "Regular", "Averiado");
    public static final int MIN_DIAS = 0;
    public static final int MAX_DIAS = 30;
    public static final int MIN_TARIFA = 1000;
    public static final int MAX_TARIFA = 100000;
    public static final int MIN_LARGO_TEXTO = 2;
    public static final int MAX_LARGO_TEXTO = 30;
    
    private int id;
    private String codigo;
    private String marca;
    private String modelo;
    private String estado;
    private String condicion;
    private int diasArriendo;
    private int tarifaDiaria;
    private Cliente cliente;

    public EquipoOutdoor(int id, String codigo, String marca, String modelo, String estado, String condicion, int diasArriendo, int tarifaDiaria) {
        this.id = id;
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
        this.condicion = condicion;
        this.diasArriendo = diasArriendo;
        this.tarifaDiaria = tarifaDiaria;
    }

    public EquipoOutdoor(String marca, String modelo, String estado, String condicion, int diasArriendo, int tarifaDiaria) {
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
        this.condicion = condicion;
        this.diasArriendo = diasArriendo;
        this.tarifaDiaria = tarifaDiaria;
    }
    public abstract String getTipoEquipo();

    public abstract int calcularCostoArriendo();

    public abstract String getCaracteristicas();

    public int getCostoArriendo() {
        return calcularCostoArriendo();
    }

    @Override
    public String generarDetalleCobro() {
        String codigoDetalle = codigo == null ? "(se asigna al registrar)" : String.valueOf(codigo);

        String clienteDetalle = cliente == null ? "Sin cliente" : cliente.getNombreCompleto() + " (" + cliente.getRun() + ")";

        return "DETALLE DE COBRO - LAGO EXPEDICIONES\n" + "----------------------------------\n" + "Código: " + codigoDetalle + "\n" + "Tipo de Equipo: " + getTipoEquipo() + "\n"
        + "Marca/Modelo: " + marca + " / " + modelo + "\n" + "Estado: " + estado + "\n" + "Condicion: " + condicion + "\n" + "Cliente: " + clienteDetalle + "\n" + 
        "Días de Arriendo: " + diasArriendo + "\n" + "Tarifa Diaria: " + tarifaDiaria + "\n";
    }

    protected String lineaTotal() {
        return "---------------------------------\n" + "TOTAL A PAGAR" + calcularCostoArriendo();
    }

    public static String siguienteEstado(String estadoActual) {
        int indice = estadoActual == null ? -1 : ESTADOS.indexOf(estadoActual);
        if (indice < 0) {
            throw new  IllegalArgumentException("Estado desconocido: " + estadoActual);
        }
        return ESTADOS.get((indice + 1) % ESTADOS.size());
    }

    public boolean puedeCambiarEstado(String nuevoEstado) {
        return estado.equals(nuevoEstado) || siguienteEstado(estado).equals(nuevoEstado);
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public int getTarifaDiaria() {
        return tarifaDiaria;
    }

    public void setTarifaDiaria(int tarifaDiaria) {
        this.tarifaDiaria = tarifaDiaria;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setClienteAsociado(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getNombreCliente() {
        return cliente == null ? "" : cliente.getNombreCompleto();
    }
}
