package objetos;

import java.util.ArrayList;

public class Categoria {
    private int id;
    private String nombre;
    private ArrayList<Producto> productos;

    public Categoria(int id, String nombre, ArrayList<Producto> productos) {
        this.id = id;
        this.nombre = nombre;
        this.productos = productos;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }
}
