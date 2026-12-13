package com.et.lagoexpediciones.controller;

import java.util.List;

import com.et.lagoexpediciones.model.Cliente;
import com.et.lagoexpediciones.model.EquipoOutdoor;
import com.et.lagoexpediciones.repository.ClienteRepository;
import com.et.lagoexpediciones.repository.EquipoRepository;

public class ClienteController {
    private ClienteRepository clienteRepository;
    private EquipoRepository equipoRepository;

    public ClienteController() {
        this.clienteRepository = new ClienteRepository();
        this.equipoRepository = new EquipoRepository();
    }

    public void registrarCliente(Cliente cliente) {
        validarCliente(cliente);
        clienteRepository.registrar(cliente);
    }

    public List<Cliente> obtenerClientes() {
        List<Cliente> clientes = clienteRepository.listar();
        List<EquipoOutdoor> equipos = equipoRepository.listar();

        for (Cliente cliente : clientes){
            for (EquipoOutdoor equipo : equipos) {
                if (equipo.getCliente() != null && equipo.getCliente().getId() == cliente.getId()){
                    cliente.agregarEquipo(equipo);
                }
            }
        }
        return clientes;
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
            throw new IllegalArgumentException("Cliente nulo");
        }
    }


    
}
