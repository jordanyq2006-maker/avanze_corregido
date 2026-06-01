package modelo;

public class Reporte {
    private String tipo;
    private String fecha;

    public Reporte(String tipo, String fecha) {
        this.tipo = tipo;
        this.fecha = fecha;
    }

    public void generarEstadisticas() {
        System.out.println("\n----- GENERANDO REPORTE -----");
        System.out.println("Tipo de reporte: " + tipo);
        System.out.println("Fecha de corte: " + fecha);
        System.out.println(" Procesando datos de asistencias y pagos...");
        System.out.println("-------------------------------\n");
    }

    public String getTipo() { return tipo; }
    public String getFecha() { return fecha; }
}