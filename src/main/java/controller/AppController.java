package controller;


import static spark.Spark.*;
import spark.ModelAndView;
import producto.Producto;
import spark.template.velocity.VelocityTemplateEngine;
import util.DbInitializer;
import util.Sql2oDAO;
import cliente.ClienteDAO;
import restaurante.RestauranteDAO;
import producto.ProductoDAO;
import pedido.PedidoDAO;
import pedido.Pedido;
import java.util.HashMap;
import java.util.List;

public class AppController {
    public static void main(String[] args) {
        DbInitializer.crearBase();

        ClienteDAO clienteDAO = new ClienteDAO();
        RestauranteDAO restauranteDAO = new RestauranteDAO();
        ProductoDAO productoDAO = new ProductoDAO();
        PedidoDAO pedidoDAO = new PedidoDAO();

        get("/cliente", (req, res) -> {
            HashMap<String, Object> model = new HashMap<>();
            model.put("clientes", clienteDAO.getAll());
            model.put("restaurantes", restauranteDAO.getAll());

            String clienteIdStr = req.queryParams("clienteId");
            if (clienteIdStr != null) {
                Integer clienteId = Integer.valueOf(clienteIdStr);
                model.put("clienteSeleccionado", clienteId);

                String restauranteIdStr = req.queryParams("restauranteId");
                if (restauranteIdStr != null) {
                    Integer restauranteId = Integer.valueOf(restauranteIdStr);
                    model.put("restauranteSeleccionado", restauranteId);
                    model.put("productos", productoDAO.getAllByRestauranteId(restauranteId));
                }
                List<Pedido> pedidos = pedidoDAO.getPedidosByClienteId(clienteId);
                List<Producto> productos = productoDAO.getAll(); // Traer todos los productos
                HashMap<Integer, Producto> productoMap = new HashMap<>();
                for (Producto prod : productos) {
                    productoMap.put(prod.getId(), prod);
                }
                model.put("pedidos", pedidos);
                model.put("productoMap", productoMap);
            }

            model.put("vista", "cliente");
            return new VelocityTemplateEngine().render(new ModelAndView(model, "templates/index.vm"));
        });


        post("/hacerPedido", (req, res) -> {
            Integer clienteId = Integer.valueOf(req.queryParams("clienteId"));
            Integer productoId = Integer.valueOf(req.queryParams("productoId"));
            pedidoDAO.create(clienteId, productoId);
            res.redirect("/cliente?clienteId=" + clienteId);
            return null;
        });

        get("/restaurant", (req, res) -> {
            HashMap<String, Object> model = new HashMap<>();
            model.put("restaurantes", restauranteDAO.getAll());

            String restauranteIdStr = req.queryParams("restauranteId");
            if (restauranteIdStr != null) {
                Integer restauranteId = Integer.valueOf(restauranteIdStr);
                model.put("pedidos", pedidoDAO.getPedidosByRestauranteId(restauranteId));
                model.put("restauranteSeleccionado", restauranteId);
            }

            model.put("vista", "restaurant");
            return new VelocityTemplateEngine().render(new ModelAndView(model, "templates/index.vm"));
        });

        post("/aceptarPedido", (req, res) -> {
            Integer pedidoId = Integer.valueOf(req.queryParams("pedidoId"));
            Integer restauranteId = Integer.valueOf(req.queryParams("restauranteId"));
            pedidoDAO.actualizarEstado(pedidoId, Pedido.Estado.ACEPTADO);
            res.redirect("/restaurant?restauranteId=" + restauranteId);
            return null;
        });

        post("/rechazarPedido", (req, res) -> {
            Integer pedidoId = Integer.valueOf(req.queryParams("pedidoId"));
            Integer restauranteId = Integer.valueOf(req.queryParams("restauranteId"));
            pedidoDAO.actualizarEstado(pedidoId, Pedido.Estado.RECHAZADO);
            res.redirect("/restaurant?restauranteId=" + restauranteId);
            return null;
        });

        get("/repartidor", (req, res) -> {
            HashMap<String, Object> model = new HashMap<>();
            model.put("pedidos", pedidoDAO.getPedidosAceptados());
            model.put("vista", "repartidor");
            return new VelocityTemplateEngine().render(new ModelAndView(model, "templates/index.vm"));
        });

        post("/llevarPedido", (req, res) -> {
            Integer pedidoId = Integer.valueOf(req.queryParams("pedidoId"));
            pedidoDAO.actualizarEstado(pedidoId, Pedido.Estado.ENTREGADO);
            res.redirect("/repartidor");
            return null;
        });
    }
}
