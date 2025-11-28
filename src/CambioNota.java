import java.util.Date; // Asegúrate de tener este import

public class CambioNota {
    private String estudianteDoc;
    private String materiaNombre;
    private double notaAnterior;
    private double notaNueva;
    private Date fecha; // El campo que generaba la advertencia

    public CambioNota(String estudianteDoc, String materiaNombre, double notaAnterior, double notaNueva) {
        this.estudianteDoc = estudianteDoc;
        this.materiaNombre = materiaNombre;
        this.notaAnterior = notaAnterior;
        this.notaNueva = notaNueva;
        this.fecha = new Date(); // Asigna la fecha/hora actual
    }

    // SOLUCIÓN: Usamos la variable 'fecha' en el toString
    @Override
    public String toString() {
        return "[" + fecha + "] Cambio: " + estudianteDoc + " en " + materiaNombre + 
               " | Nota: " + notaAnterior + " -> " + notaNueva;
    }
    
    // Opcional: Agregar un getter también quita la advertencia
    public Date getFecha() {
        return fecha;
    }
    
    public double getNotaAnterior() { 
        return notaAnterior; 
    }
}