package com.et.lagoexpediciones.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.et.lagoexpediciones.model.Cliente;

public interface ClienteDAO {
    boolean registrarCliente(Cliente cliente) throws SQLException;
    ArrayList<Cliente> obtenerTodos() throws SQLException;
    boolean actualizarCliente(Cliente cliente) throws SQLException;
    boolean eliminarCliente(int id) throws SQLException;
}
