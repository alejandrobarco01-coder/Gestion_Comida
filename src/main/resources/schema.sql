CREATE TABLE gestion (
                         id SERIAL PRIMARY KEY,
                         nombre VARCHAR(20) NOT NULL,
                         descripcion VARCHAR(255),
                         precio NUMERIC(10,2) NOT NULL CHECK (precio >= 0),
                         orden INT NOT NULL CHECK (orden >= 0),
);