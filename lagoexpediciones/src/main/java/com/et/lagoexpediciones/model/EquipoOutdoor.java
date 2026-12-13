package com.et.lagoexpediciones.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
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
        this(marca, modelo, estado, condicion, diasArriendo, tarifaDiaria);
        this.id = id;
        this.codigo = codigo;
    }

    public EquipoOutdoor(String marca, String modelo, String estado, String condicion, int diasArriendo, int tarifaDiaria) {
        setMarca(marca);
        setMarca(marca);
        setEstado(estado);
        setCondicion(condicion);
        setDiasArriendo(diasArriendo);
        setTarifaDiaria(tarifaDiaria);
    }
    public abstract String getTipoEquipo();

    public abstract int calcularCostoArriendo();

    public abstract String getCaracteristicas();

    @Override
    public String generarDetalleCobro() {
        String codigoDetalle = codigo == null ? "(se asigna al registrar)" : String.valueOf(codigo);

        String clienteDetalle = cliente == null ? "Sin cliente" : cliente.getNombreCompleto() + " (" + cliente.getRun() + ")";

        return "DETALLE DE COBRO - LAGO EXPEDICIONES\n" + "----------------------------------\n" + "Código: " + codigoDetalle + "\n" + "Tipo de Equipo: " + getTipoEquipo() + "\n"
        + "Marca/Modelo: " + marca + " / " + modelo + "\n" + "Estado: " + estado + "\n" + "Condicion: " + condicion + "\n" + "Cliente: " + clienteDetalle + "\n" + 
        "Días de Arriendo: " + diasArriendo + "\n" + "Tarifa Diaria: " + formatearMonto(tarifaDiaria) + "\n";
    }

    protected String lineaTotal() {
        return "---------------------------------\n" + "TOTAL A PAGAR" + formatearMonto(calcularCostoArriendo());
    }

    public static String formatearMonto(int monto) {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols();
        simbolos.setGroupingSeparator('.');
        simbolos.setMinusSign('-');
        return new DecimalFormat("$#,##0", simbolos).format(monto);
    }

    public static String siguienteEstado(String estadoActual) {
        int indice = estadoActual == null ? -1 : ESTADOS.indexOf(estadoActual);
        if (indice < 0) {
            throw new  IllegalArgumentException("Estado desconocido: " + estadoActual);
        }
        return ESTADOS.get((indice + 1) % ESTADOS.size());
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacío.");
        }
        String limpio = valor.trim();
        if (limpio.length() < MIN_LARGO_TEXTO || limpio.length() > MAX_LARGO_TEXTO) {
            throw new IllegalArgumentException("El campo " + campo + " debe tener entre " + MIN_LARGO_TEXTO + " y " + MAX_LARGO_TEXTO + " caracteres");
        }
        return limpio;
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

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = validarTexto(marca, "marca");
    }
    
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = validarTexto(modelo, "Modelo");
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (!ESTADOS.contains(estado)) {
            throw new IllegalArgumentException("Estado no válido. Opciones: " + ESTADOS);
        }
        this.estado = estado;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        if (!CONDICIONES.contains(condicion)) {
            throw new IllegalArgumentException("Condición no válida. Opciones: " + CONDICIONES);
        }
        this.condicion = condicion;
    }

    public int getDiasArriendo() {
        return diasArriendo;
    }

    public void setDiasArriendo(int diasArriendo) {
        if (diasArriendo < MIN_DIAS || diasArriendo > MAX_DIAS) {
            throw new IllegalArgumentException("Los días de arriendo deben estar entre " + MIN_DIAS + " y " + MAX_DIAS + ".");
        }
        this.diasArriendo = diasArriendo;
    }

    public int getTarifaDiaria() {
        return tarifaDiaria;
    }

    public void setTarifaDiaria(int tarifaDiaria) {
        if (tarifaDiaria < MIN_TARIFA || tarifaDiaria > MAX_TARIFA) {
            throw new IllegalArgumentException("La tarifa diaria debe estar entre " + MIN_TARIFA + " y " + MAX_TARIFA + ".");
        }
        this.tarifaDiaria = tarifaDiaria;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getNombreCliente() {
        return cliente == null ? "" : cliente.getNombreCompleto();
    }
}
