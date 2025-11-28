public class GestorInscripciones {
    private Cola solicitudesPendientes;

    public GestorInscripciones() {
        this.solicitudesPendientes = new Cola();
    }

    public void agregarSolicitud(SolicitudInscripcion solicitud) {
        solicitudesPendientes.encolar(solicitud);
        System.out.println("Solicitud recibida: " + solicitud);
    }

    public void procesarSiguienteSolicitud() {
        if (solicitudesPendientes.esVacia()) {
            System.out.println("No hay solicitudes pendientes.");
            return;
        }
        
        SolicitudInscripcion solicitud = (SolicitudInscripcion) solicitudesPendientes.desencolar();
        // Lógica de negocio: Asignar materia al estudiante
        // Nota: Deberíamos agregar un método en Profesor o Estudiante para vincular, 
        // por ahora solo simulamos el proceso.
        System.out.println("PROCESANDO: Inscripción aprobada para " + solicitud.estudiante.getApellido() + 
                           " en la materia " + solicitud.materia.getNombre());
    }
    
    // --- MÉTODO RECURSIVO ADICIONAL (Vaciar cola) ---
    public void procesarTodoRecursivo() {
        if (solicitudesPendientes.esVacia()) {
            System.out.println("Todas las solicitudes han sido procesadas.");
            return;
        }
        procesarSiguienteSolicitud();
        procesarTodoRecursivo();
    }
}