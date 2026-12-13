package com.et.lagoexpediciones.dao;

import java.sql.SQLException;
import java.util.List;

import com.et.lagoexpediciones.model.EquipoOutdoor;

public interface EquipoDAO {
    boolean registrarEquipo(EquipoOutdoor equipo) throws SQLException;
    List<EquipoOutdoor> obtenerTodos() throws SQLException;
    boolean actualizarEquipo(EquipoOutdoor equipo) throws SQLException;
    boolean eliminarEquipo(int id) throws SQLException;
    int contarArriendosActivos(int clienteId) throws SQLException;
}
