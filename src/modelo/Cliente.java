package modelo;
import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String cedula;
    private String nombre;
    private String correo;
    private String telefono;
    private double peso;
    private double altura;
    private Membresia membresia;

    private String medidasInicioMes;
    private String medidasFinMes;
    private List<Asistencia> historialAsistencias = new ArrayList<>();

    public Cliente(String cedula, String nombre, String correo, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.peso = 70.0;
        this.altura = 1.70;
        this.medidasInicioMes = "Sin registrar";
        this.medidasFinMes = "Sin registrar";
    }

    public Cliente(String cedula, String nombre, String correo, String telefono, double peso, double altura) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.peso = peso;
        this.altura = altura;
        this.medidasInicioMes = "Sin registrar";
        this.medidasFinMes = "Sin registrar";
    }

    public void obtenerRecomendacionRutina() {
        System.out.println("\n========================================================");
        System.out.println("SISTEMA INTELIGENTE DE RUTINAS PARA: " + nombre.toUpperCase());
        System.out.println("Parámetros de Evaluación -> Peso: " + peso + " kg | Altura: " + altura + " m");

        if (membresia == null || membresia.getTier() > 2) {
            System.out.println("⚠️ NOTA: Tu membresía actual (Tier " + (membresia != null ? membresia.getTier() : "Ninguna") + ") no incluye rutinas personalizadas.");
            System.out.println("Mostrando rutina básica estándar para acondicionamiento:");
        } else {
            System.out.println(" Membresía Tier " + membresia.getTier() + " Verificada. Generando rutina avanzada:");
        }

        System.out.println("\n[EJERCICIOS DE PECHO]");
        System.out.println("- Press banca (con mancuernas o barra)\n- Press inclinado (con mancuernas o barra)\n- Fondos (rack o maquina)\n- Aperturas laterales (mancuerna o maquina)");

        System.out.println("\n[EJERCICIOS DE ESPALDA]");
        System.out.println("- Jalon al pecho (en maquina)\n- Remo con barra (en maquina o con barra)\n- Peso muerto (con mancuerna o con barra)");

        System.out.println("\n[EJERCICIOS DE PIERNA]");
        System.out.println("- Sentadillas\n- Peso Muerto\n- Prensa de piernas\n- Peso muerto rumano\n- Puente de glúteos");

        System.out.println("\n[EJERCICIOS DE BRAZOS]");
        System.out.println("- Curl con mancuernas\n- Curl en banco inclinado\n- Fondos de tríceps\n- Flexiones de diamantes\n- Extensión por encima de la cabeza");
        System.out.println("========================================================");
    }

    public void mostrarProgresoComposicion() {
        System.out.println("\n--- SEGUIMIENTO DE COMPOSICIÓN CORPORAL ---");
        System.out.println("Medidas Iniciales (Inicio de Mes): " + medidasInicioMes);
        System.out.println("Medidas de Control (Final de Mes): " + medidasFinMes);
        System.out.println("Asistencias registradas este mes: " + historialAsistencias.size());
    }

    public void setMembresia(Membresia membresia) { this.membresia = membresia; }
    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
    public double getPeso() { return peso; }
    public double getAltura() { return altura; }
    public Membresia getMembresia() { return membresia; }
    public List<Asistencia> getHistorialAsistencias() { return historialAsistencias; }

    public void setMedidasInicioMes(String medidas) { this.medidasInicioMes = medidas; }
    public void setMedidasFinMes(String medidas) { this.medidasFinMes = medidas; }

    @Override
    public String toString() {
        String info = "Cliente: " + nombre + " (C.I: " + cedula + ")";
        if (membresia != null) {
            info += " | Plan contratado: TIER " + membresia.getTier() + " | Estado: " + (membresia.isEstado() ? "Activo" : "Inactivo");
        } else {
            info += " | Sin membresía activa actualmente.";
        }
        return info;
    }
}