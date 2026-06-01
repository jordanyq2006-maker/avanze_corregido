package modelo;

public class Membresia {
    private int tier; // Nivel 1, 2, 3 o 4
    private String fechaInicio;
    private String fechaFin;
    private boolean estado;

    public Membresia(int tier, String fechaInicio, String fechaFin, boolean estado) {
        this.tier = tier;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }

    public void mostrarBeneficios() {
        System.out.println("\n========================================================");
        System.out.println("DETALLE DE ACCESOS - MEMBRESÍA TIER " + tier);
        System.out.println("Vigencia: Desde " + fechaInicio + " hasta " + fechaFin);
        System.out.println("--------------------------------------------------------");

        // Beneficios comunes acumulativos por Tiers
        System.out.println("  Área de Pesas (Gimnasio General)");
        System.out.println("  Área de Bailoterapia");

        if (tier <= 3) {
            System.out.println("  Área de CrossFit");
            System.out.println("  Piscina Olímpica");
        }
        if (tier <= 2) {
            System.out.println("  Análisis Integral de Composición Corporal");
            System.out.println("  Recomendación de Rutina Automatizada");
            System.out.println("  Pase de Invitación Exclusivo (1 Persona)");
        }
        if (tier == 1) {
            System.out.println("  Acceso Completo al Spa de Bienestar");
            System.out.println("  Seguimiento de Progreso Mensual Avanzado");
            System.out.println("  Pase de Invitación Ampliado (2 Personas)");
        }
        System.out.println("========================================================");
    }

    public int getTier() { return tier; }
    public boolean isEstado() { return estado; }
    public String getFechaInicio() { return fechaInicio; }
    public String getFechaFin() { return fechaFin; }
}