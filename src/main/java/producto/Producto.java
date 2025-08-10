package producto;

public class Producto {
    private Integer id;
    private String nombre;
    private Double precio;
    private Integer restauranteId;

    public Producto() {}

    public Producto(Integer id, String nombre, Double precio, Integer restauranteId) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.restauranteId = restauranteId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getRestauranteId() {
        return restauranteId;
    }

    public void setRestauranteId(Integer restauranteId) {
        this.restauranteId = restauranteId;
    }
}
