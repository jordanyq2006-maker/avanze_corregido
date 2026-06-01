package modelo;

public class Respaldo {
    private String fechaCopia;
    private String rutaArchivo;
    private String estadoCopia;

    public Respaldo(String fechaCopia, String rutaArchivo) {
        this.fechaCopia = fechaCopia;
        this.rutaArchivo = rutaArchivo;
        this.estadoCopia = "Pendiente";
    }

    public void generarRespaldo() {
        System.out.println("\n----- INICIANDO COPIA DE SEGURIDAD -----");
        System.out.println(" Extrayendo datos de Clientes, Membresías y Pagos...");
        this.estadoCopia = "Completado";
        System.out.println(" Respaldo guardado exitosamente el " + fechaCopia);
        System.out.println(" Ubicación: " + rutaArchivo);
        System.out.println("-------------------------------------------\n");
    }

    public void restaurarRespaldo() {
        System.out.println(" Restaurando sistema desde la copia de seguridad: " + rutaArchivo + "...");
        System.out.println(" ¡¡¡Restauración completada!!! ");
    }

    public String getEstadoCopia() { return estadoCopia; }
}