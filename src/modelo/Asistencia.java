package modelo;

public class Asistencia {
    private String fecha;
    private String hora;
    private boolean acceso;

    public Asistencia(String fecha, String hora, boolean acceso) {
        this.fecha = fecha;
        this.hora = hora;
        this.acceso = acceso;
    }

    public void registrarEntrada() {
        if (acceso) {
            System.out.println(" Entrada permitida y registrada el " + fecha + " a las " + hora);
        } else {
            System.out.println(" Acceso denegado. Revise el estado de la membresía o el Tier contratado.");
        }
    }

    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public boolean isAcceso() { return acceso; }
}