package com.et.lagoexpediciones.repository;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import com.et.lagoexpediciones.dao.ClienteDAO;
import com.et.lagoexpediciones.dao.impl.ClienteDAOImpl;
import com.et.lagoexpediciones.model.Cliente;

public class ClienteRepository {
    private final ClienteDAO clienteDAO;

    public ClienteRepository() {
        this.clienteDAO = new ClienteDAOImpl();
    }

    public void registrar(Cliente cliente) {
        try {
            if (!clienteDAO.registrarCliente(cliente)) {
                throw new IllegalStateException("No se registró el cliente.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new IllegalArgumentException("Ya existe un cliente con el RUN " + cliente.getRun() + ".", e);
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar el cliente", e);
        }
    }

    public List<Cliente> listar() {
        try {
            return clienteDAO.obtenerTodos();
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar clientes", e);
        }
    }

    public void actualizar(Cliente cliente) {
        try {
            if (!clienteDAO.actualizarCliente(cliente)) {
                throw new IllegalStateException("El cliente no fue actualizado porque no existe.");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new IllegalArgumentException("Ya existe un cliente con el RUN " + cliente.getRun() + ".", e);
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el cliente", e);
        }
    }

    public void eliminar(int id) {
        try {
            if (!clienteDAO.eliminarCliente(id)) {
                throw new IllegalStateException("El cliente no fue eliminado porque no existe.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el cliente", e);
        }
    }
}
