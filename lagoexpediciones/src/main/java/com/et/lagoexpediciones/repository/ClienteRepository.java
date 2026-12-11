package com.et.lagoexpediciones.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import com.et.lagoexpediciones.dao.ClienteDAO;
import com.et.lagoexpediciones.model.Cliente;

public class ClienteRepository {
    private final ClienteDAO clienteDAO;

    public ClienteRepository(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public void registrar(Cliente cliente) {
        try {
            if (!clienteDAO.registrarCliente(cliente)) {
                throw new IllegalStateException("No se registró el cliente.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar el cliente", e);
        }
    }

    public ArrayList<Cliente> listar() {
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
