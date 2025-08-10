package producto;

import org.sql2o.Connection;
import util.Sql2oDAO;
import java.util.List;

public class ProductoDAO {

    public List<Producto> getAllByRestauranteId(Integer restauranteId) {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            return con.createQuery("SELECT id, nombre, precio, restaurante_id as restauranteId FROM producto WHERE restaurante_id = :restauranteId")
                    .addParameter("restauranteId", restauranteId)
                    .executeAndFetch(Producto.class);
        }
    }

    public Producto getById(Integer id) {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            return con.createQuery("SELECT id, nombre, precio, restaurante_id as restauranteId FROM producto WHERE id = :id")
                    .addParameter("id", id)
                    .executeAndFetchFirst(Producto.class);
        }
    }
    public List<Producto> getAll() {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            return con.createQuery(
                    "SELECT id, nombre, precio, restaurante_id AS restauranteId FROM producto ORDER BY id"
            ).executeAndFetch(Producto.class);
        }
    }
}