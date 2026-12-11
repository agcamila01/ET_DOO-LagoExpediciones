package com.et.lagoexpediciones.controller;

import java.util.ArrayList;

import com.et.lagoexpediciones.dao.impl.ClienteDAOImpl;
import com.et.lagoexpediciones.dao.impl.EquipoDAOImpl;
import com.et.lagoexpediciones.model.Cliente;
import com.et.lagoexpediciones.repository.ClienteRepository;
import com.et.lagoexpediciones.repository.EquipoRepository;

public class ClienteController {
    private ClienteRepository clienteRepository;
    private EquipoRepository equipoRepository;

    public ClienteController() {
        this.clienteRepository = new ClienteRepository(new ClienteDAOImpl());
        this.equipoRepository = new EquipoRepository(new EquipoDAOImpl());
    }

    public void registrarCliente(Cliente cliente) {
        validarCliente(cliente);
        clienteRepository.registrar(cliente);
    }

    public ArrayList<Cliente> obtenerClientes() {
        return clienteRepository.listar();
    }

    public void actualizarCliente(Cliente cliente) {
        validarCliente(cliente);

        if (cliente.getId() <= 0) {
            throw new IllegalArgumentException("Seleccione un cliente de la tabla.");
        }

        clienteRepository.actualizar(cliente);
    }

    public void eliminarCliente(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Seleccione un cliente de la tabla.");
        }

        int arriendosActivos = equipoRepository.contarArriendosActivos(id);
        if (arriendosActivos > 0) {
            throw new  IllegalArgumentException("No se puede eliminar el cliente porque tiene " + arriendosActivos + " equipo(s) arrendado(s). Primero deben devolverse.");
        }
        clienteRepository.eliminar(id);
    }

    public void validarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente nulo.");
        }

        if (cliente.getRun() == null || cliente.getRun().isBlank()) {
            throw new IllegalArgumentException("El campo 'RUN' no puede estar vacío.");
        }

        if (cliente.getNombre() == null || cliente.getNombre().isBlank()) {
            throw new IllegalArgumentException("El campo 'Nombre' no puede estar vacío.");
        }

        if (cliente.getApellido() == null || cliente.getApellido().isBlank()) {
            throw new IllegalArgumentException("El campo 'Apellido' no puede estar vacío.");
        }

        if (cliente.getTelefono() == null || cliente.getTelefono().isBlank()) {
            throw new IllegalArgumentException("El campo 'Telefono' no puede estar vacío.");
        }

        if (cliente.getCorreo() == null || cliente.getCorreo().isBlank()) {
            throw new IllegalArgumentException("El campo 'Correo' no puede estar vacío.");
        }

        if (!cliente.getCorreo().contains("@")) {
            throw new IllegalArgumentException("El correo no tiene un formato válido");
        }
    }


    
}
