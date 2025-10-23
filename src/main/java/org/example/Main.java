package org.example;

import objetos.*;
import org.json.JSONArray;
import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try {
            String contenido = new String(Files.readAllBytes(Paths.get("src/main/resources/tienda.json")));
            JSONObject json = new JSONObject(contenido);

            JSONObject tiendaObj = json.getJSONObject("tienda");

            JSONArray categoriasArr = tiendaObj.getJSONArray("categorias");
            ArrayList<Categoria> categorias = new ArrayList<>();

            for (int i = 0; i < categoriasArr.length(); i++) {
                JSONObject cat = categoriasArr.getJSONObject(i);
                int id = cat.getInt("id");
                String nombre = cat.getString("nombre");

                JSONArray productosArr = cat.getJSONArray("productos");
                ArrayList<Producto> productos = new ArrayList<>();

                for (int j = 0; j < productosArr.length(); j++) {
                    JSONObject prod = productosArr.getJSONObject(j);
                    int pid = prod.getInt("id");
                    String pnombre = prod.getString("nombre");
                    float precio = prod.getFloat("precio");
                    String descripcion = prod.getString("descripcion");
                    JSONObject caracteristicasObj = prod.getJSONObject("caracteristicas");

                    Map<String, Object> caracteristicas = caracteristicasObj.toMap();
                    int inventario = prod.getInt("inventario");

                    productos.add(new Producto(pid, pnombre, precio, descripcion, caracteristicas, inventario));
                }

                categorias.add(new Categoria(id, nombre, productos));
            }

            JSONArray usuariosArr = tiendaObj.getJSONArray("usuarios");
            ArrayList<Usuario> usuarios = new ArrayList<>();

            for (int i = 0; i < usuariosArr.length(); i++) {
                JSONObject u = usuariosArr.getJSONObject(i);
                int id = u.getInt("id");
                String nombre = u.getString("nombre");
                String email = u.getString("email");

                JSONObject dir = u.getJSONObject("direccion");
                Direccion direccion = new Direccion(
                        dir.getString("calle"),
                        dir.getInt("numero"),
                        dir.getString("ciudad"),
                        dir.getString("pais")
                );

                JSONArray historialArr = u.getJSONArray("historialCompras");
                ArrayList<Compra> historial = new ArrayList<>();
                for (int j = 0; j < historialArr.length(); j++) {
                    JSONObject compra = historialArr.getJSONObject(j);
                    historial.add(new Compra(
                            compra.getInt("productoId"),
                            compra.getInt("cantidad"),
                            compra.getString("fecha")
                    ));
                }

                usuarios.add(new Usuario(id, nombre, email, direccion, historial));
            }

            Tienda tienda = new Tienda(tiendaObj.getString("nombre"), categorias, usuarios);

            System.out.println("Tienda: " + tienda.getNombre());
            System.out.println("\nCategorías disponibles:");
            for (Categoria c : tienda.getCategorias()) {
                System.out.println("ID" + + c.getId() +  " - " + c.getNombre());
                for (Producto p : c.getProductos()) {
                    System.out.println("   Producto: ID" + p.getId() + " " + p.getNombre() + " | $" + p.getPrecio() + " | Descripcion: " + p.getDescripcion() + " | Inventario: " + p.getInventario());
                    System.out.println("Caracteristicas: " + p.getCaracteristicas());
                    System.out.println("");
                }
            }

            System.out.println("\nUsuarios registrados:");
            for (Usuario u : tienda.getUsuarios()) {
                System.out.println("- " + u.getNombre() + " (" + u.getEmail() + ")");
                System.out.println("  Ciudad: " + u.getDireccion().getCiudad());
                System.out.println("  Compras:");
                for (Compra c : u.getHistorialCompras()) {
                    System.out.println("  ID" + c.getId() + " - Cantidad: " + c.getCantidad() + " - Fecha: " + c.getFecha());
                }
                System.out.println();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}