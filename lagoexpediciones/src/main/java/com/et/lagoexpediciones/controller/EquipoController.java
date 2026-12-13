package com.et.lagoexpediciones.controller;

import java.util.List;

import com.et.lagoexpediciones.model.Cliente;
import com.et.lagoexpediciones.model.EquipoOutdoor;
import com.et.lagoexpediciones.repository.EquipoRepository;

public class EquipoController {
    public static final int MAX_ARRIENDOS_ACTIVOS = 3;
    private static final String ESTADO_DISPONIBLE = EquipoOutdoor.ESTADOS.get(0);
    private static final String ESTADO_ARRENDADO = EquipoOutdoor.ESTADOS.get(1);
    private static final String ESTADO_EN_LIMPIEZA = EquipoOutdoor.ESTADOS.get(2);
    private static final String CONDICION_AVERIADO = EquipoOutdoor.CONDICIONES.get(2);

    private EquipoRepository equipoRepository;

    public EquipoController() {
        this.equipoRepository = new EquipoRepository();
    }

    public void registrarEquipo(EquipoOutdoor equipo) {
        validarEquipo(equipo);

        equipo.setEstado(ESTADO_DISPONIBLE);
        equipo.setDiasArriendo(0);
        equipo.setCliente(null);
        equipoRepository.registrar(equipo);
    }

    public List<EquipoOutdoor> obtenerEquipos() {
        return equipoRepository.listar();
    }

    public void actualizarEquipo(EquipoOutdoor equipo) {
        validarEquipo(equipo);

        if (equipo.getId() <= 0) {
            throw new IllegalArgumentException("Seleccione un equipo de la tabla.");
        }

        if (ESTADO_ARRENDADO.equals(equipo.getEstado())) {
            throw new IllegalStateException("No se puede actualizar el equipo "
                    + equipo.getCodigo() + " porque está arrendado. Primero debe devolverse.");
        }
        equipoRepository.actualizar(equipo);
    }

    public void eliminarEquipo(EquipoOutdoor equipo) {
        validarSeleccion(equipo);
        if (ESTADO_ARRENDADO.equals(equipo.getEstado())) {
            throw new IllegalStateException("No se puede eliminar el equipo " + equipo.getCodigo()
                    + " porque está arrendado. Primero debe devolverse.");
        }
        equipoRepository.eliminar(equipo.getId());
    }

    public void arrendarEquipo(EquipoOutdoor equipo, Cliente cliente, int dias) {
        validarSeleccion(equipo);

        if (cliente == null || cliente.getId() <= 0) {
            throw new IllegalArgumentException("Seleccione el cliente que arrienda el equipo.");
        }

        validarEstadoActual(equipo, ESTADO_DISPONIBLE, "arrendar");

        if (CONDICION_AVERIADO.equals(equipo.getCondicion())) {
            throw new IllegalStateException(
                    "No se puede arrendar un equipo en condición '" + CONDICION_AVERIADO + "'.");
        }
        if (dias < 1 || dias > EquipoOutdoor.MAX_DIAS) {
            throw new IllegalArgumentException(
                    "Los días de arriendo deben estar entre 1 y " + EquipoOutdoor.MAX_DIAS + ".");
        }

        int arriendosActivos = equipoRepository.contarArriendosActivos(cliente.getId());
        if (arriendosActivos >= MAX_ARRIENDOS_ACTIVOS) {
            throw new IllegalStateException(
                    "El cliente " + cliente.getNombreCompleto() + " ya tiene " + arriendosActivos +
                            " arriendos activos. Se alcanzó el límite permitido de " + MAX_ARRIENDOS_ACTIVOS + ".");

        }
        guardarCambioDeEstado(equipo, EquipoOutdoor.siguienteEstado(equipo.getEstado()), cliente, dias);
    }

    public void devolverEquipo(EquipoOutdoor equipo) {
        validarSeleccion(equipo);
        validarEstadoActual(equipo, ESTADO_ARRENDADO, "devolver");
        guardarCambioDeEstado(equipo, EquipoOutdoor.siguienteEstado(equipo.getEstado()), null,
                equipo.getDiasArriendo());
    }

    public void terminarLimpieza(EquipoOutdoor equipo) {
        validarSeleccion(equipo);
        validarEstadoActual(equipo, ESTADO_EN_LIMPIEZA, "terminar la limpieza de");
        guardarCambioDeEstado(equipo, EquipoOutdoor.siguienteEstado(equipo.getEstado()), null, 0);
    }

    private void guardarCambioDeEstado(EquipoOutdoor equipo, String nuevoEstado, Cliente nuevoCliente, int nuevosDias) {
        String estadoAnterior = equipo.getEstado();
        Cliente clienteAnterior = equipo.getCliente();
        int diasAnteriores = equipo.getDiasArriendo();

        equipo.setEstado(nuevoEstado);
        equipo.setCliente(nuevoCliente);
        equipo.setDiasArriendo(nuevosDias);

        try {
            equipoRepository.actualizar(equipo);
        } catch (RuntimeException e) {
            equipo.setEstado(estadoAnterior);
            equipo.setCliente(clienteAnterior);
            equipo.setDiasArriendo(diasAnteriores);
            throw e;
        }
    }

    private void validarSeleccion(EquipoOutdoor equipo) {
        if (equipo == null || equipo.getId() <= 0) {
            throw new IllegalArgumentException("Seleccione un equipo de la tabla.");

        }
    }

    private void validarEstadoActual(EquipoOutdoor equipo, String estadoEsperado, String accion) {
        if (!estadoEsperado.equals(equipo.getEstado())) {
            throw new IllegalStateException(
                    "Solo se puede " + accion + " un equipo en estado '" + estadoEsperado + "'. El equipo "
                            + equipo.getCodigo() + " está '" + equipo.getEstado() + "'.");
        }
    }

    public void validarEquipo(EquipoOutdoor equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("Equipo nulo.");
        }
    }
}
