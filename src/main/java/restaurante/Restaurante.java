package restaurante;

import producto.Producto;
import java.util.List;

public class Restaurante {
    private Integer id;
    private String nombre;
    private List<Producto> catalogo;

    public Restaurante() {}

    public Restaurante(Integer id, String nombre, List<Producto> catalogo) {
        this.id = id;
        this.nombre = nombre;
        this.catalogo = catalogo;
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

    public List<Producto> getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(List<Producto> catalogo) {
        this.catalogo = catalogo;
    }
}
