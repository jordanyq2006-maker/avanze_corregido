package interfaz;

import modelo.Asistencia;
import modelo.Cliente;
import negocio.GestorGimnasio;
import negocio.GestorProducto;
import java.util.Scanner;

public class ConsolaGym {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorGimnasio gestor = new GestorGimnasio();
        GestorProducto gestorProductos = new GestorProducto();
        gestor.cargarDatosIniciales();

        gestorProductos.registrarNuevoProducto("P01", "Monster Energy", 3.25, 10);
        gestorProductos.registrarNuevoProducto("P02", "Proteína Whey (Scoop)", 3.00, 15);
        gestorProductos.registrarNuevoProducto("P03", "Agua Mineral", 1.00, 30);

        int opcion = 0;

        System.out.println("\n----- Bienvenido al Sistema de APOLO Fitness Center -----");

        while (opcion != 5) {
            System.out.println("\n----- MENÚ PRINCIPAL -----");
            System.out.println("1. Administrar Clientes y Membresías (Módulo 1)");
            System.out.println("2. Administrar Productos del Bar");
            System.out.println("3. Seguimiento de Progreso y Beneficios (Módulo 3)");
            System.out.println("4. Registrar Asistencia");
            System.out.println("5. Salir");
            System.out.print("Elija una opción: ");

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1:
                    int opcion1 = 0;
                    while (opcion1 != 5) {
                        System.out.println("\n----- MENÚ CLIENTES Y MEMBRESÍAS -----");
                        System.out.println("1. Registrar nuevo cliente (Por Terminal)");
                        System.out.println("2. Asignar membresía Tier a cliente");
                        System.out.println("3. Ver todos los clientes");
                        System.out.println("4. Consultar Recomendación de Rutina (Módulo 2)");
                        System.out.println("5. Salir al menú principal");
                        System.out.print("Elija una opción: ");
                        opcion1 = Integer.parseInt(scanner.nextLine());

                        switch (opcion1) {
                            case 1:
                                System.out.print("Cédula: ");
                                String cedula = scanner.nextLine();
                                System.out.print("Nombre: ");
                                String nombre = scanner.nextLine();
                                System.out.print("Correo: ");
                                String correo = scanner.nextLine();
                                System.out.print("Teléfono: ");
                                String telefono = scanner.nextLine();
                                System.out.print("Peso (kg): ");
                                double peso = Double.parseDouble(scanner.nextLine());
                                System.out.print("Altura (m): ");
                                double altura = Double.parseDouble(scanner.nextLine());
                                gestor.registrarClienteCompleto(cedula, nombre, correo, telefono, peso, altura);
                                break;
                            case 2:
                                System.out.print("Ingrese la cédula del cliente: ");
                                String cedBuscada = scanner.nextLine();
                                System.out.print("Tipo de Plan Tier (1, 2, 3 o 4): ");
                                int tier = Integer.parseInt(scanner.nextLine());
                                System.out.print("Fecha Inicio (DD/MM/AAAA): ");
                                String inicio = scanner.nextLine();
                                System.out.print("Fecha Fin (DD/MM/AAAA): ");
                                String fin = scanner.nextLine();
                                gestor.registrarMembresiaTier(cedBuscada, tier, inicio, fin);
                                break;
                            case 3:
                                gestor.mostrarClientes();
                                break;
                            case 4:
                                System.out.print("Ingrese la cédula del cliente para recomendar rutina: ");
                                String cedRutina = scanner.nextLine();
                                Cliente cRutina = gestor.buscarClientePorCedula(cedRutina);
                                if (cRutina != null) {
                                    cRutina.obtenerRecomendacionRutina();
                                } else {
                                    System.out.println("Error: Cliente no encontrado.");
                                }
                                break;
                            case 5:
                                System.out.println("Regresando...");
                                break;
                            default:
                                System.out.println("Opción no válida.");
                        }
                    }
                    break;

                case 2:
                    int opcion2 = 0;
                    while (opcion2 != 4) {
                        System.out.println("\n----- MENÚ BAR / PRODUCTOS -----");
                        System.out.println("1. Registrar Venta");
                        System.out.println("2. Registrar Ingreso de Stock");
                        System.out.println("3. Ver Stock Completo");
                        System.out.println("4. Salir al menú principal");
                        System.out.print("Elija una opción: ");
                        opcion2 = Integer.parseInt(scanner.nextLine());

                        switch (opcion2) {
                            case 1:
                                System.out.print("Ingrese código del producto: ");
                                String codVenta = scanner.nextLine();
                                System.out.print("Cantidad a vender: ");
                                int cantVenta = Integer.parseInt(scanner.nextLine());
                                gestorProductos.registrarVenta(codVenta, cantVenta);
                                break;
                            case 2:
                                System.out.print("Ingrese código del producto: ");
                                String codIngreso = scanner.nextLine();
                                System.out.print("Cantidad que ingresa: ");
                                int cantIngreso = Integer.parseInt(scanner.nextLine());
                                gestorProductos.registrarIngreso(codIngreso, cantIngreso);
                                break;
                            case 3:
                                gestorProductos.mostrarInventario();
                                break;
                            case 4:
                                System.out.println("Regresando...");
                                break;
                            default:
                                System.out.println("Opción no válida.");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese la cédula del cliente a consultar: ");
                    String cedulaConsulta = scanner.nextLine();
                    Cliente cliente = gestor.buscarClientePorCedula(cedulaConsulta);

                    if (cliente == null) {
                        System.out.println("Error: No se encontró ningún cliente con esa cédula.");
                        break;
                    }

                    int opcion3 = 0;
                    while (opcion3 != 5) {
                        System.out.println("\n=== SEGUIMIENTO Y ESTADO: " + cliente.getNombre().toUpperCase() + " ===");
                        System.out.println("1. Ver historial de asistencias");
                        System.out.println("2. Ver beneficios de la Membresía");
                        System.out.println("3. Registrar/Ver Composición Corporal (Módulo 3)");
                        System.out.println("4. Ver información de contacto");
                        System.out.println("5. Regresar al menú principal");
                        System.out.print("Elija una opción: ");
                        opcion3 = Integer.parseInt(scanner.nextLine());

                        switch (opcion3) {
                            case 1:
                                System.out.println("\n--- ASISTENCIAS ---");
                                if (cliente.getHistorialAsistencias().isEmpty()) {
                                    System.out.println("El cliente aún no tiene asistencias registradas.");
                                } else {
                                    for (Asistencia a : cliente.getHistorialAsistencias()) {
                                        System.out.println("Fecha: " + a.getFecha() + " | Hora: " + a.getHora() + " | Acceso: " + (a.isAcceso() ? "Permitido" : "Denegado"));
                                    }
                                }
                                break;
                            case 2:
                                if (cliente.getMembresia() != null) {
                                    cliente.getMembresia().mostrarBeneficios();
                                } else {
                                    System.out.println("El cliente no tiene ninguna membresía registrada.");
                                }
                                break;
                            case 3:
                                System.out.println("\n1. Registrar medidas de inicio de mes");
                                System.out.println("2. Registrar medidas de fin de mes");
                                System.out.println("3. Mostrar Historial Comparativo");
                                System.out.print("Seleccione: ");
                                int subOp = Integer.parseInt(scanner.nextLine());
                                if (subOp == 1) {
                                    System.out.print("Ingrese datos (Ej: Peso: 70kg, Grasa: 15%): ");
                                    cliente.setMedidasInicioMes(scanner.nextLine());
                                    System.out.println("¡Medidas iniciales guardadas con éxito!");
                                } else if (subOp == 2) {
                                    System.out.print("Ingrese datos (Ej: Peso: 68kg, Grasa: 13%): ");
                                    cliente.setMedidasFinMes(scanner.nextLine());
                                    System.out.println("¡Medidas finales guardadas con éxito!");
                                } else if (subOp == 3) {
                                    cliente.mostrarProgresoComposicion();
                                }
                                break;
                            case 4:
                                System.out.println("\n--- DATOS DE CONTACTO ---");
                                System.out.println("Correo: " + cliente.getCorreo());
                                System.out.println("Teléfono: " + cliente.getTelefono());
                                System.out.println("Físico: " + cliente.getPeso() + " kg | " + cliente.getAltura() + " m");
                                break;
                            case 5:
                                System.out.println("Regresando...");
                                break;
                            default:
                                System.out.println("Opción no válida.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- REGISTRO DE ASISTENCIA ---");
                    System.out.print("Ingrese la cédula del cliente: ");
                    String cedulaAsistencia = scanner.nextLine();

                    Cliente clienteAsistencia = gestor.buscarClientePorCedula(cedulaAsistencia);

                    if (clienteAsistencia != null) {
                        boolean tieneAcceso = false;
                        if (clienteAsistencia.getMembresia() != null && clienteAsistencia.getMembresia().isEstado()) {
                            tieneAcceso = true;
                        }

                        System.out.print("Ingrese la fecha (DD/MM/AAAA): ");
                        String fechaAsis = scanner.nextLine();
                        System.out.print("Ingrese la hora (HH:MM): ");
                        String horaAsis = scanner.nextLine();

                        Asistencia nuevaAsistencia = new Asistencia(fechaAsis, horaAsis, tieneAcceso);
                        nuevaAsistencia.registrarEntrada();
                        clienteAsistencia.getHistorialAsistencias().add(nuevaAsistencia);
                    } else {
                        System.out.println("Error: No se encontró ningún cliente con esa cédula.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción del menú principal no válida.");
                    break;
            }
        }
        scanner.close();
    }
}