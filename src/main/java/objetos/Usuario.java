package objetos;

import java.util.ArrayList;

public class Usuario {
    private int id;
    private String nombre;
    private String email;
    private Direccion direccion;
    private ArrayList<Compra> historialCompras;

    public Usuario(int id, String nombre, String email, Direccion direccion, ArrayList<Compra> historialCompras) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
        this.historialCompras = historialCompras;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public ArrayList<Compra> getHistorialCompras() {
        return historialCompras;
    }

    public void CompraAdd(Compra newCompra) {
        historialCompras.add(newCompra);
    }

    public void CompraRemove(int id) {
        for (Compra compra : historialCompras) {
            if (compra.getId() == id) {
                historialCompras.remove(compra);
            }
        }

    }
}
