package restaurante;
import org.sql2o.Connection;
import util.Sql2oDAO;
import java.util.List;

public class RestauranteDAO {

    public List<Restaurante> getAll() {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            return con.createQuery("SELECT * FROM restaurante")
                    .executeAndFetch(Restaurante.class);
        }
    }


}
