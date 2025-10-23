package objetos;

import java.util.ArrayList;

public class Tienda {
    private String nombre;
    private ArrayList<Categoria> categorias;
    private ArrayList<Usuario> usuarios;


    public Tienda(String nombre, ArrayList<Categoria> categorias, ArrayList<Usuario> usuarios) {
        this.nombre = nombre;
        this.categorias = categorias;
        this.usuarios = usuarios;
    }
    public String getNombre() {
        return nombre;
    }

    public ArrayList<Categoria> getCategorias() {
        return categorias;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }
}
