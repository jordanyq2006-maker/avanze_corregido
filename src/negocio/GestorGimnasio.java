package negocio;

import modelo.Cliente;
import modelo.Membresia;
import java.util.ArrayList;
import java.util.List;

public class GestorGimnasio {
    private List<Cliente> listaClientes;

    public GestorGimnasio() {
        this.listaClientes = new ArrayList<>();
    }

    public void cargarDatosIniciales() {
        Cliente c1 = new Cliente("1711111111", "Andrés Mendoza", "andres@apolo.com", "099111222", 82.5, 1.80);
        c1.setMembresia(new Membresia(1, "01/05/2026", "01/05/2027", true));
        listaClientes.add(c1);

        Cliente c2 = new Cliente("1722222222", "Blanca Torres", "blanca@apolo.com", "099333444", 61.2, 1.63);
        c2.setMembresia(new Membresia(2, "10/05/2026", "10/11/2026", true));
        listaClientes.add(c2);

        Cliente c3 = new Cliente("1733333333", "Carlos Jacome", "carlos@apolo.com", "099555666", 95.0, 1.76);
        c3.setMembresia(new Membresia(3, "15/05/2026", "15/08/2026", true));
        listaClientes.add(c3);

        Cliente c4 = new Cliente("1744444444", "Diana Paredes", "diana@apolo.com", "099777888", 54.0, 1.58);
        c4.setMembresia(new Membresia(4, "20/05/2026", "20/06/2026", true));
        listaClientes.add(c4);

        System.out.println(">>> Éxito: 4 clientes iniciales asignados a los Tiers 1, 2, 3 y 4 cargados.");
    }

    public void registrarCliente(String cedula, String nombre, String correo, String telefono) {
        Cliente nuevoCliente = new Cliente(cedula, nombre, correo, telefono);
        listaClientes.add(nuevoCliente);
        System.out.println(" Cliente registrado con éxito.");
    }

    public void registrarClienteCompleto(String cedula, String nombre, String correo, String telefono, double peso, double altura) {
        Cliente nuevoCliente = new Cliente(cedula, nombre, correo, telefono, peso, altura);
        listaClientes.add(nuevoCliente);
        System.out.println(" Cliente deportivo registrado con éxito por terminal.");
    }

    public void registrarMembresiaTier(String cedula, int tier, String fechaInicio, String fechaFin) {
        for (Cliente c : listaClientes) {
            if (c.getCedula().equals(cedula)) {
                Membresia m = new Membresia(tier, fechaInicio, fechaFin, true);
                c.setMembresia(m);
                System.out.println(" Membresía TIER " + tier + " asignada con éxito al cliente " + c.getNombre());
                return;
            }
        }
        System.out.println(" Error: Cliente no encontrado.");
    }

    public void mostrarClientes() {
        System.out.println("\n----- LISTA DE CLIENTES -----");
        if (listaClientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        } else {
            for (Cliente c : listaClientes) {
                System.out.println(c.toString());
            }
        }
    }

    public Cliente buscarClientePorCedula(String cedula) {
        for (Cliente c : listaClientes) {
            if (c.getCedula().trim().equals(cedula.trim())) {
                return c;
            }
        }
        return null;
    }
}