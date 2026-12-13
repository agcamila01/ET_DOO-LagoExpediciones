package com.et.lagoexpediciones.repository;

import java.sql.SQLException;
import java.util.List;

import com.et.lagoexpediciones.dao.EquipoDAO;
import com.et.lagoexpediciones.dao.impl.EquipoDAOImpl;
import com.et.lagoexpediciones.model.EquipoOutdoor;

public class EquipoRepository {
    private final EquipoDAO equipoDAO;

    public EquipoRepository() {
        this.equipoDAO = new EquipoDAOImpl();
    }

    public void registrar(EquipoOutdoor equipoOutdoor) {
        try {
            if (!equipoDAO.registrarEquipo(equipoOutdoor)) {
                throw new IllegalStateException("No se registró el equipo");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar el equipo", e);
        }
    }

    public List<EquipoOutdoor> listar() {
        try {
            return equipoDAO.obtenerTodos();
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar equipos", e);
        }
    }

    public void actualizar(EquipoOutdoor equipoOutdoor) {
        try {
            if (!equipoDAO.actualizarEquipo(equipoOutdoor)) {
                throw new IllegalStateException("El equipo no fue actualizado porque no existe.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el equipo", e);
        }
    }

    public void eliminar(int id) {
        try {
            if (!equipoDAO.eliminarEquipo(id)) {
                throw new IllegalStateException("El equipo no fue eliminado porque no existe.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el equipo", e);
        }
    }

    public int contarArriendosActivos(int clienteId) {
        try {
            return equipoDAO.contarArriendosActivos(clienteId);
        } catch (SQLException e) {
            throw new RuntimeException("Error al contar los arriendos activos del cliente", e);
        }
    } 
}
