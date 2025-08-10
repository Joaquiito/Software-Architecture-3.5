package cliente;

import org.sql2o.Connection;
import util.Sql2oDAO;
import java.util.List;

public class ClienteDAO {

    public List<Cliente> getAll() {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            return con.createQuery("SELECT * FROM cliente")
                    .executeAndFetch(Cliente.class);
        }
    }

    public Cliente getById(Integer id) {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            return con.createQuery("SELECT * FROM cliente WHERE id = :id")
                    .addParameter("id", id)
                    .executeAndFetchFirst(Cliente.class);
        }
    }
}
