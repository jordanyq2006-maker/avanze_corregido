package modelo;

public class Pago {
    private String codigo;
    private String fecha;
    private double total;

    public Pago(String codigo, String fecha, double total) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.total = total;
    }

    public void registrarPago() {
        System.out.println(" Pago con código " + codigo + " registrado exitosamente en el sistema.");
    }

    public void generarComprobante() {
        System.out.println("\n----- COMPROBANTE DE PAGO -----");
        System.out.println("Código de transacción: " + codigo);
        System.out.println("Fecha: " + fecha);
        System.out.println("Total pagado: $" + total);
        System.out.println("---------------------------------\n");
    }

    public String getCodigo() { return codigo; }
    public double getTotal() { return total; }
}