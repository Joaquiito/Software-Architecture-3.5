package util;

import org.sql2o.Connection;
import org.sql2o.Sql2o;

public class DbInitializer {

    public static void crearBase() {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            con.createQuery("DROP TABLE IF EXISTS pedido").executeUpdate();
            con.createQuery("DROP TABLE IF EXISTS producto").executeUpdate();
            con.createQuery("DROP TABLE IF EXISTS restaurante").executeUpdate();
            con.createQuery("DROP TABLE IF EXISTS repartidor").executeUpdate();
            con.createQuery("DROP TABLE IF EXISTS cliente").executeUpdate();

            con.createQuery("CREATE TABLE cliente (" +
                    "id SERIAL PRIMARY KEY," +
                    "username VARCHAR(100) NOT NULL)").executeUpdate();

            con.createQuery("CREATE TABLE repartidor (" +
                    "id SERIAL PRIMARY KEY," +
                    "nombre VARCHAR(100) NOT NULL)").executeUpdate();

            con.createQuery("CREATE TABLE restaurante (" +
                    "id SERIAL PRIMARY KEY," +
                    "nombre VARCHAR(100) NOT NULL)").executeUpdate();

            con.createQuery("CREATE TABLE producto (" +
                    "id SERIAL PRIMARY KEY," +
                    "nombre VARCHAR(100) NOT NULL," +
                    "precio DECIMAL(10,2) NOT NULL," +
                    "restaurante_id INTEGER REFERENCES restaurante(id))").executeUpdate();

            con.createQuery("CREATE TABLE pedido (" +
                    "id SERIAL PRIMARY KEY," +
                    "cliente_id INTEGER REFERENCES cliente(id)," +
                    "producto_id INTEGER REFERENCES producto(id)," +
                    "estado VARCHAR(20) NOT NULL)").executeUpdate();

            for (int i = 1; i <= 10; i++) {
                con.createQuery("INSERT INTO cliente (username) VALUES (:username)")
                        .addParameter("username", "cliente" + i)
                        .executeUpdate();
            }

            con.createQuery("INSERT INTO repartidor (nombre) VALUES (:nombre)")
                    .addParameter("nombre", "repartidor1")
                    .executeUpdate();

            for (int i = 1; i <= 3; i++) {
                con.createQuery("INSERT INTO restaurante (nombre) VALUES (:nombre)")
                        .addParameter("nombre", "restaurante" + i)
                        .executeUpdate();
            }

            for (int i = 1; i <= 20; i++) {
                int restauranteId = (i % 3) + 1;
                con.createQuery("INSERT INTO producto (nombre, precio, restaurante_id) VALUES (:nombre, :precio, :restaurante_id)")
                        .addParameter("nombre", "producto" + i)
                        .addParameter("precio", 10.0 + i)
                        .addParameter("restaurante_id", restauranteId)
                        .executeUpdate();
            }
        }
    }
}
