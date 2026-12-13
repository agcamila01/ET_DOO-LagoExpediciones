DROP TABLE IF EXISTS equipo_outdoor CASCADE CONSTRAINTS;
DROP TABLE IF EXISTS clientes CASCADE CONSTRAINTS;
DROP TABLE IF EXISTS EQUIPO_OUTDOOR CASCADE CONSTRAINTS;
DROP TABLE IF EXISTS CLIENTES CASCADE CONSTRAINTS;

CREATE TABLE clientes (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    run VARCHAR2(10) NOT NULL UNIQUE,
    nombre VARCHAR2(40) NOT NULL,
    apellido VARCHAR2(40) NOT NULL,
    telefono VARCHAR2(12) NOT NULL,
    correo VARCHAR2(80) NOT NULL
);

CREATE TABLE equipo_outdoor (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tipo_equipo VARCHAR2(9) NOT NULL CHECK (tipo_equipo IN ('Carpa', 'Kayak', 'Bicicleta')),
    codigo VARCHAR2(10) GENERATED ALWAYS AS ('LE-' || TO_CHAR(id, 'FM000')) VIRTUAL,
    marca VARCHAR2(30) NOT NULL,
    modelo VARCHAR2(30) NOT NULL,
    estado VARCHAR2(11) DEFAULT 'Disponible' NOT NULL CHECK (estado IN ('Disponible', 'Arrendado', 'En Limpieza')),
    condicion VARCHAR2(8) DEFAULT 'Bueno' NOT NULL CHECK (condicion IN ('Bueno', 'Regular', 'Averiado')),
    dias_arriendo NUMBER(2) DEFAULT 0 NOT NULL CHECK (dias_arriendo BETWEEN 0 AND 30),
    tarifa_diaria NUMBER(6) NOT NULL CHECK (tarifa_diaria BETWEEN 1000 AND 10000),

    capacidad_personas NUMBER(2) CHECK (capacidad_personas BETWEEN 1 AND 10),
    es_impermeable CHAR(1) CHECK (es_impermeable IN ('S', 'N')),

    cantidad_plazas NUMBER(1) CHECK (cantidad_plazas BETWEEN 1 AND 3),
    capacidad_maxima NUMBER(3) CHECK (capacidad_maxima BETWEEN 50 AND 250),

    tipo_bicicleta VARCHAR2(13) CHECK (tipo_bicicleta IN ('Mountain Bike', 'Gravel', 'Trekking', 'Ruta', 'Urbana')),
    aro NUMBER(3,1) CHECK (aro BETWEEN 1 AND 99.9),
    cliente_id NUMBER REFERENCES clientes(id),

    CHECK(
        (tipo_equipo = 'Carpa'
        AND capacidad_personas IS NOT NULL AND es_impermeable IS NOT NULL
        AND cantidad_plazas IS NULL AND capacidad_maxima IS NULL
        AND tipo_bicicleta IS NULL AND aro IS NULL)

        OR (tipo_equipo = 'Kayak'
        AND cantidad_plazas IS NOT NULL AND capacidad_maxima IS NOT NULL
        AND capacidad_personas IS NULL AND es_impermeable IS NULL
        AND tipo_bicicleta IS NULL AND aro IS NULL)

        OR (tipo_equipo = 'Bicicleta'
        AND tipo_bicicleta IS NOT NULL AND aro IS NOT NULL
        AND capacidad_personas IS NULL AND es_impermeable IS NULL
        AND cantidad_plazas IS NULL AND capacidad_maxima IS NULL)
    ),

    CHECK (
        (estado = 'Arrendado' AND cliente_id IS NOT NULL AND dias_arriendo >= 1)
        OR (estado <> 'Arrendado' AND cliente_id IS NULL)
    )
);

INSERT INTO clientes (run, nombre, apellido, telefono, correo) 
VALUES ('11111111-1', 'Camila', 'Aguilar', '+56911111111', 'camila.aguilar@correo.cl');
INSERT INTO clientes (run, nombre, apellido, telefono, correo)
VALUES ('22222222-2', 'Marianny', 'Sanchez', '+56922222222', 'marianny.sanchez@correo.cl');
INSERT INTO clientes (run, nombre, apellido, telefono, correo)
VALUES ('33333333-3', 'Evelin', 'Vidal', '+56933333333', 'evelin.vidal@correo.cl');

INSERT INTO equipo_outdoor (tipo_equipo, marca, modelo, estado, condicion, dias_arriendo, tarifa_diaria, capacidad_personas, es_impermeable)
VALUES ('Carpa', 'Doite', 'Tunnel 4', 'Disponible', 'Bueno', 0, 8000, 4, 'S');
INSERT INTO equipo_outdoor (tipo_equipo, marca, modelo, estado, condicion, dias_arriendo, tarifa_diaria, capacidad_personas, es_impermeable, cliente_id)
VALUES ('Carpa', 'Coleman', 'Sundome 2', 'Arrendado', 'Regular', 3, 5000, 2, 'N', 1);

INSERT INTO equipo_outdoor (tipo_equipo, marca, modelo, estado, condicion, dias_arriendo, tarifa_diaria, cantidad_plazas, capacidad_maxima)
VALUES ('Kayak', 'Intex', 'Explorer 2', 'Disponible', 'Bueno', 0, 9000, 2, 180);
INSERT INTO equipo_outdoor (tipo_equipo, marca, modelo, estado, condicion, dias_arriendo, tarifa_diaria, cantidad_plazas, capacidad_maxima)
VALUES ('Kayak', 'Pelican', 'Sentinel 100X', 'En Limpieza', 'Bueno', 2, 8000, 1, 125);

INSERT INTO equipo_outdoor (tipo_equipo, marca, modelo, estado, condicion, dias_arriendo, tarifa_diaria, tipo_bicicleta, aro)
VALUES ('Bicicleta', 'Trek', 'Marlin 5', 'Disponible', 'Bueno', 0, 10000, 'Mountain Bike', 29);
INSERT INTO equipo_outdoor (tipo_equipo, marca, modelo, estado, condicion, dias_arriendo, tarifa_diaria, tipo_bicicleta, aro, cliente_id)
VALUES ('Bicicleta', 'Oxford', 'Pulse', 'Arrendado', 'Regular', 5, 6000, 'Urbana', 26, 2);

COMMIT;

SELECT * FROM clientes ORDER BY id ASC;
SELECT * FROM equipo_outdoor ORDER BY id ASC;
