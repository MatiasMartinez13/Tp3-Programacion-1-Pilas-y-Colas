import java.util.Date;

public class SolicitudInscripcion {
    public Estudiante estudiante;
    public Materia materia;
    public Date fechaSolicitud;

    public SolicitudInscripcion(Estudiante estudiante, Materia materia) {
        this.estudiante = estudiante;
        this.materia = materia;
        this.fechaSolicitud = new Date();
    }

    @Override
    public String toString() {
        return "Solicitud: " + estudiante.getNombre() + " -> " + materia.getNombre();
    }
}
