package pedido;

public class Pedido {
    private Integer id;
    private Integer clienteId;  // This needs to match the database column cliente_id
    private Integer productoId; // This matches producto_id
    private Estado estado;

    public enum Estado {
        PENDIENTE, ACEPTADO, RECHAZADO, ENTREGADO
    }

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getClienteId() { return clienteId; }
    public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }

    public Integer getProductoId() { return productoId; }
    public void setProductoId(Integer productoId) { this.productoId = productoId; }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }
}
