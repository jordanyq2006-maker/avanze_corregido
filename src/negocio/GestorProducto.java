package negocio;

import modelo.Producto;
import java.util.ArrayList;
import java.util.List;

public class GestorProducto {
    private List<Producto> inventario;

    public GestorProducto() {
        this.inventario = new ArrayList<>();
    }

    public void registrarNuevoProducto(String codigo, String nombre, double precio, int stockInicial) {
        Producto nuevo = new Producto(codigo, nombre, precio, stockInicial);
        inventario.add(nuevo);
        System.out.println("Producto '" + nombre + "' registrado en el Bar del Gimnasio.");
    }

    public void registrarIngreso(String codigo, int cantidad) {
        for (Producto prod : inventario) {
            if (prod.getCodigo().equals(codigo)) {
                prod.actualizarStock(cantidad);
                System.out.println("Ingreso de Bar exitoso: Se añadieron " + cantidad + " unidades a " + prod.getNombre());
                return;
            }
        }
        System.out.println("Error: Producto con código " + codigo + " no encontrado.");
    }

    public void registrarVenta(String codigo, int cantidad) {
        for (Producto prod : inventario) {
            if (prod.getCodigo().equals(codigo)) {
                if (prod.getStock() >= cantidad) {
                    prod.actualizarStock(-cantidad);
                    double totalVenta = prod.getPrecio() * cantidad;
                    System.out.println("Venta en Bar exitosa: " + cantidad + " x " + prod.getNombre() + " | Total: $" + totalVenta);
                } else {
                    System.out.println("Error: Stock insuficiente en el Bar. Stock actual: " + prod.getStock());
                }
                return;
            }
        }
        System.out.println("Error: Producto con código " + codigo + " no encontrado.");
    }

    public void mostrarInventario() {
        System.out.println("\n--- INVENTARIO DE PRODUCTOS (BAR DEL GIMNASIO) ---");
        if (inventario.isEmpty()) {
            System.out.println("No hay consumibles registrados en el inventario.");
        } else {
            for (Producto prod : inventario) {
                System.out.println("Cód: " + prod.getCodigo() +
                        " | Nombre: " + prod.getNombre() +
                        " | Precio: $" + prod.getPrecio() +
                        " | Stock Bar: " + prod.getStock() + " unidades");
            }
        }
        System.out.println("-------------------------------------------------");
    }
}