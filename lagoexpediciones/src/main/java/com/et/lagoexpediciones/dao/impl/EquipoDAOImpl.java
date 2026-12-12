package com.et.lagoexpediciones.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import com.et.lagoexpediciones.dao.EquipoDAO;
import com.et.lagoexpediciones.database.ConexionDB;
import com.et.lagoexpediciones.model.Bicicleta;
import com.et.lagoexpediciones.model.Carpa;
import com.et.lagoexpediciones.model.Cliente;
import com.et.lagoexpediciones.model.EquipoOutdoor;
import com.et.lagoexpediciones.model.Kayak;

public class EquipoDAOImpl implements EquipoDAO {
    @Override
    public boolean registrarEquipo(EquipoOutdoor equipo) throws SQLException {
        String insertSQL = """
                INSERT INTO equipo_outdoor (tipo_equipo, marca, modelo, estado, condicion, dias_arriendo, tarifa_diaria,
                capacidad_personas, es_impermeable, cantidad_plazas, capacidad_maxima, tipo_bicicleta, aro)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection connection = ConexionDB.getConexion(); 
             PreparedStatement ps = connection.prepareStatement(insertSQL)) {
            asignarParametrosComunes(ps, equipo);
            asignarParametrosEspecificos(ps, equipo, 8);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public ArrayList<EquipoOutdoor> obtenerTodos() throws SQLException {
        ArrayList<EquipoOutdoor> listaEquipos = new ArrayList<>();

        String selectSQL = """
                SELECT e.id, e.codigo, e.tipo_equipo, e.marca, e.modelo, e.estado, e.condicion, e.dias_arriendo, e.tarifa_diaria,
                e.capacidad_personas, e.es_impermeable, e.cantidad_plazas, e.capacidad_maxima, e.tipo_bicicleta, e.aro,
                e.cliente_id, c.run, c.nombre, c.apellido, c.telefono, c.correo
                FROM equipo_outdoor e
                LEFT JOIN clientes c ON e.cliente_id = c.id
                ORDER BY e.id ASC
                """;
        try (Connection connection = ConexionDB.getConexion(); 
             PreparedStatement ps = connection.prepareStatement(selectSQL); 
             ResultSet rs = ps.executeQuery()) {
            
            while(rs.next()) {
                int id = rs.getInt("id");
                String codigo = rs.getString("codigo");
                String tipoEquipo = rs.getString("tipo_equipo");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                String estado = rs.getString("estado");
                String condicion = rs.getString("condicion");
                int diasArriendo = rs.getInt("dias_arriendo");
                int tarifaDiaria = rs.getInt("tarifa_diaria");

                EquipoOutdoor equipo;
                if ("Carpa".equals(tipoEquipo)) {
                    int capacidadPersonas = rs.getInt("capacidad_personas");
                    boolean esImpermeable = "S".equals(rs.getString("es_impermeable"));
                    equipo = new Carpa(id, codigo, marca, modelo, estado, condicion, diasArriendo, tarifaDiaria, capacidadPersonas, esImpermeable);
                } else if ("Kayak".equals(tipoEquipo)) {
                    int cantidadPlazas = rs.getInt("cantidad_plazas");
                    int capacidadMaxima = rs.getInt("capacidad_maxima");
                    equipo = new Kayak(id, codigo, marca, modelo, estado, condicion, diasArriendo, tarifaDiaria, cantidadPlazas, capacidadMaxima);
                } else if ("Bicicleta".equals(tipoEquipo)) {
                    String tipoBicicleta = rs.getString("tipo_bicicleta");
                    double aro = rs.getDouble("aro");
                    equipo = new Bicicleta(id, codigo, marca, modelo, estado, condicion, diasArriendo, tarifaDiaria, tipoBicicleta, aro);
                } else {
                    throw new SQLException("El Equipo solo puede ser Carpa, Kayak o Bicicleta.");
                }

                int clienteId = rs.getInt("cliente_id");
                if (!rs.wasNull()) {
                    Cliente cliente = new Cliente(clienteId, rs.getString("run"), rs.getString("nombre"), rs.getString("apellido"), rs.getString("telefono"), rs.getString("correo"));
                    equipo.setCliente(cliente);
                }
                listaEquipos.add(equipo);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar equipos: " + e.getMessage());
            throw e;
        }
        return listaEquipos;
    }

    @Override
    public boolean actualizarEquipo(EquipoOutdoor equipo) throws SQLException {
        String updateSQL = """
                UPDATE equipo_outdoor SET tipo_equipo = ?, marca = ?, modelo = ?, estado = ?, condicion = ?, dias_arriendo = ?, tarifa_diaria = ?,
                capacidad_personas = ?, es_impermeable = ?, cantidad_plazas = ?, capacidad_maxima = ?, tipo_bicicleta = ?, aro = ?, cliente_id = ?
                WHERE id = ?
                """;
        try (Connection connection = ConexionDB.getConexion(); 
             PreparedStatement ps = connection.prepareStatement(updateSQL)) {
            asignarParametrosComunes(ps, equipo);
            asignarParametrosEspecificos(ps, equipo, 8);
            asignarCliente(ps, equipo, 14);
            ps.setInt(15, equipo.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public boolean eliminarEquipo(int id) throws SQLException {
        String deleteSQL = "DELETE FROM equipo_outdoor WHERE id = ?";
        try (Connection connection = ConexionDB.getConexion();
             PreparedStatement ps = connection.prepareStatement(deleteSQL)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar el equipo: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public int contarArriendosActivos(int clienteID) throws SQLException {
        String countSQL = "SELECT COUNT(*) FROM equipo_outdoor WHERE cliente_id = ? AND estado = 'Arrendado'";
        try (Connection connection = ConexionDB.getConexion();
             PreparedStatement ps = connection.prepareStatement(countSQL)){
            ps.setInt(1, clienteID);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error al contar arriendos activos: " + e.getMessage());
            throw e;
        }
    }

    private void asignarCliente(PreparedStatement ps, EquipoOutdoor equipo, int posicion) throws SQLException {
        if (equipo.getCliente() == null) {
            ps.setNull(posicion, Types.INTEGER);
        } else {
            ps.setInt(posicion, equipo.getCliente().getId());
        }
    }

    private void asignarParametrosComunes(PreparedStatement ps, EquipoOutdoor equipo) throws SQLException {
        ps.setString(1, equipo.getTipoEquipo());
        ps.setString(2, equipo.getMarca());
        ps.setString(3, equipo.getModelo());
        ps.setString(4, equipo.getEstado());
        ps.setString(5, equipo.getCondicion());
        ps.setInt(6, equipo.getDiasArriendo());
        ps.setInt(7, equipo.getTarifaDiaria());
    }

    private void asignarParametrosEspecificos(PreparedStatement ps, EquipoOutdoor equipo, int primerEspecifico) throws SQLException {
        if (equipo instanceof Carpa carpa) {
            ps.setInt(primerEspecifico, carpa.getCapacidadPersonas());
            ps.setString(primerEspecifico + 1, carpa.isEsImpermeable() ? "S" : "N");
            ps.setNull(primerEspecifico + 2, Types.INTEGER);
            ps.setNull(primerEspecifico + 3, Types.INTEGER);
            ps.setNull(primerEspecifico + 4, Types.VARCHAR);
            ps.setNull(primerEspecifico + 5, Types.DOUBLE);
        } else if (equipo instanceof Kayak kayak) {
            ps.setNull(primerEspecifico, Types.INTEGER);
            ps.setNull(primerEspecifico + 1, Types.CHAR);
            ps.setInt(primerEspecifico + 2, kayak.getCantidadPlazas());
            ps.setInt(primerEspecifico + 3, kayak.getCapacidadMaxima());
            ps.setNull(primerEspecifico + 4, Types.VARCHAR);
            ps.setNull(primerEspecifico + 5, Types.DOUBLE);
        } else if (equipo instanceof Bicicleta bicicleta) {
            ps.setNull(primerEspecifico, Types.INTEGER);
            ps.setNull(primerEspecifico + 1, Types.CHAR);
            ps.setNull(primerEspecifico + 2, Types.INTEGER);
            ps.setNull(primerEspecifico + 3, Types.INTEGER);
            ps.setString(primerEspecifico + 4, bicicleta.getTipoBicicleta());
            ps.setDouble(primerEspecifico + 5, bicicleta.getAro());
        } else {
            throw new SQLException("El equipo sólo puede ser del tipo Carpa, Kayak o Bicicleta");
        }
    }
}