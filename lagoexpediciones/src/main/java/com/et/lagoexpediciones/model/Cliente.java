package com.et.lagoexpediciones.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    public static final int MIN_LARGO_RUN = 9;
    public static final int MAX_LARGO_RUN = 10;
    public static final int MIN_LARGO_NOMBRE = 2;
    public static final int MAX_LARGO_NOMBRE = 40;
    public static final int MIN_LARGO_TELEFONO = 9;
    public static final int MAX_LARGO_TELEFONO = 12;
    public static final int MIN_LARGO_CORREO = 5;
    public static final int MAX_LARGO_CORREO = 80;

    private int id;
    private String run;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;

    private final List<EquipoOutdoor> equiposArrendados = new ArrayList<>();
    
    public Cliente(int id, String run, String nombre, String apellido, String telefono, String correo) {
        this(run, nombre, apellido, telefono, correo);
        this.id = id;
    }


    public Cliente(String run, String nombre, String apellido, String telefono, String correo) {
        setRun(run);
        setNombre(nombre);
        setApellido(apellido);
        setTelefono(telefono);
        setCorreo(correo);
    }

    private static String validarNoVacio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo '" + campo + "' no puede estar vacío.");
        }
        return valor.trim();
    }

    private static String validarLargo(String valor, String campo, int minimo, int maximo) {
        String limpio = validarNoVacio(valor, campo);
        if (limpio.length() < minimo || limpio.length() > maximo) {
            throw new IllegalArgumentException("El campo '" + campo + "' debe tener entre " + minimo +  " y " + maximo + " caracteres.");
        }
        return limpio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRun() {
        return run;
    }

    public void setRun(String run) {
        this.run = validarLargo(run, "RUN" , MIN_LARGO_RUN, MAX_LARGO_RUN);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = validarLargo(nombre, "Nombre", MIN_LARGO_NOMBRE, MAX_LARGO_NOMBRE);
    }

    public String getApellido() {
        return apellido;
    }
    
    public void setApellido(String apellido) {
        this.apellido = validarLargo(apellido, "Apellido", MIN_LARGO_NOMBRE, MAX_LARGO_NOMBRE);
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = validarLargo(telefono, "Telefono", MIN_LARGO_TELEFONO, MAX_LARGO_TELEFONO);
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        String limpio = validarLargo(correo, "Correo", MIN_LARGO_CORREO, MAX_LARGO_CORREO);
        if (!limpio.contains("@")) {
            throw new IllegalArgumentException("El correo no tiene un formato válido.");
        }
        this.correo = limpio;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public List<EquipoOutdoor> getEquiposArrendados() {
        return List.copyOf(equiposArrendados);
    }

    public void agregarEquipo(EquipoOutdoor equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo.");
        }
        equiposArrendados.add(equipo);
    }

    public String getCodigosEquipos() {
        String codigos = "";
        for (EquipoOutdoor equipo : equiposArrendados) {
            if (codigos.isEmpty()) {
                codigos = equipo.getCodigo();
            } else {
                codigos = codigos + ", " + equipo.getCodigo();
            }
        }
        return codigos;
    }
}
