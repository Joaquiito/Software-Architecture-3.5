package pedido;

import org.sql2o.Connection;
import util.Sql2oDAO;
import java.util.List;

public class PedidoDAO {

    public void create(Integer clienteId, Integer productoId) {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            con.createQuery("INSERT INTO pedido (cliente_id, producto_id, estado) VALUES (:clienteId, :productoId, :estado)")
                    .addParameter("clienteId", clienteId)
                    .addParameter("productoId", productoId)
                    .addParameter("estado", Pedido.Estado.PENDIENTE.name())
                    .executeUpdate();
        }
    }

    public List<Pedido> getPedidosByRestauranteId(Integer restauranteId) {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            return con.createQuery(
                            "SELECT p.id, p.cliente_id AS clienteId, p.producto_id AS productoId, p.estado " +
                                    "FROM pedido p " +
                                    "JOIN producto pr ON p.producto_id = pr.id " +
                                    "WHERE pr.restaurante_id = :restauranteId " +
                                    "ORDER BY p.id"
                    )
                    .addParameter("restauranteId", restauranteId)
                    .executeAndFetch(Pedido.class);
        }
    }


    public List<Pedido> getPedidosAceptados() {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            return con.createQuery(
                    "SELECT id, cliente_id AS clienteId, producto_id AS productoId, estado " +
                            "FROM pedido " +
                            "WHERE estado = 'ACEPTADO' " +
                            "ORDER BY id"
            ).executeAndFetch(Pedido.class);
        }
    }


    public Pedido getById(Integer id) {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            return con.createQuery("SELECT * FROM pedido WHERE id = :id")
                    .addParameter("id", id)
                    .executeAndFetchFirst(Pedido.class);
        }
    }

    public void actualizarEstado(Integer pedidoId, Pedido.Estado estado) {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            con.createQuery("UPDATE pedido SET estado = :estado WHERE id = :id")
                    .addParameter("estado", estado.name())
                    .addParameter("id", pedidoId)
                    .executeUpdate();
        }
    }

    public List<Pedido> getPedidosByClienteId(Integer clienteId) {
        try (Connection con = Sql2oDAO.sql2o.open()) {
            return con.createQuery(
                            "SELECT id, cliente_id AS clienteId, producto_id AS productoId, estado " +
                                    "FROM pedido WHERE cliente_id = :clienteId ORDER BY id")
                    .addParameter("clienteId", clienteId)
                    .executeAndFetch(Pedido.class);
        }
    }

}
