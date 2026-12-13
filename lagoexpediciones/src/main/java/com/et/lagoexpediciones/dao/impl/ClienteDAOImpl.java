package com.et.lagoexpediciones.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.et.lagoexpediciones.dao.ClienteDAO;
import com.et.lagoexpediciones.database.ConexionDB;
import com.et.lagoexpediciones.model.Cliente;


public class ClienteDAOImpl implements ClienteDAO {
    @Override
    public boolean registrarCliente(Cliente cliente) throws SQLException {
        String insertSQL = """
                INSERT INTO clientes (run, nombre, apellido, telefono, correo)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                ps.setString(1, cliente.getRun());
                ps.setString(2, cliente.getNombre());
                ps.setString(3, cliente.getApellido());
                ps.setString(4, cliente.getTelefono());
                ps.setString(5, cliente.getCorreo());
                return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public List<Cliente> obtenerTodos() throws SQLException {
        List<Cliente> listaClientes = new ArrayList<>();

        String selectSQL = """
            SELECT id, run, nombre, apellido, telefono, correo
            FROM clientes ORDER BY id ASC
            """;

        try (Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(selectSQL);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String run = rs.getString("run");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String telefono = rs.getString("telefono");
                String correo = rs.getString("correo");

                Cliente cliente;
                cliente = new Cliente(id, run, nombre, apellido, telefono, correo);
                listaClientes.add(cliente);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar los clientes: " + e.getMessage());
            throw e;
        } 
        return  listaClientes;
    }

    @Override
    public boolean actualizarCliente(Cliente cliente) throws SQLException {
        String updateSQL = """
            UPDATE clientes SET run = ?, nombre = ?, apellido = ?, telefono = ?, correo = ?
            WHERE id = ?
            """;

        try (Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(updateSQL)) {
            ps.setString(1, cliente.getRun());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellido());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getCorreo());
            
            ps.setInt(6, cliente.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
           System.err.println("Error al actualizar: " + e.getMessage());
           throw e;
        }
    }

    @Override
    public boolean eliminarCliente(int id) throws SQLException {
        String deleteSQL = "DELETE FROM clientes WHERE id = ?";
        try (Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(deleteSQL)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar el cliente seleccionado: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public Cliente buscarPorId(int id) throws SQLException {
        String selectSQL = """
         SELECT id, run, nombre, apellido, telefono, correo 
         FROM clientes WHERE id = ? """; 

        try (Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(selectSQL)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(rs.getInt("id"), rs.getString("run"), rs.getString("nombre"), rs.getString("apellido"), rs.getString("telefono"), rs.getString("correo"));
                }
                return null;
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar el cliente: " + e.getMessage());
            throw e;
        }           
    }
}
