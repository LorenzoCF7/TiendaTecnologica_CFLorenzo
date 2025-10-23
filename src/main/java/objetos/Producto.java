package objetos;

import java.util.Map;

public class Producto {
    private int id;
    private String nombre;
    private float precio;
    private String descripcion;
    private Map<String, Object> caracteristicas;
    private int inventario;

    public Producto(int id, String nombre, float precio, String descripcion, Map<String, Object> caracteristicas, int inventario) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.caracteristicas = caracteristicas;
        this.inventario = inventario;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Map<String, Object> getCaracteristicas() {
        return caracteristicas;
    }

    public int getInventario() {
        return inventario;
    }
}
