public class Universidad {

    private ListaEnlazada miembros;

    private HistorialCambios historial;
    private GestorInscripciones gestorInscripciones;

    public Universidad() {
        this.miembros = new ListaEnlazada();
        this.historial = new HistorialCambios();
        this.gestorInscripciones = new GestorInscripciones();
    }


    public void agregarMiembro(MiembroUniversidad miembro) {
        miembros.agregar(miembro);
    }

    public void listarMiembros() {
        Nodo actual = miembros.getPrimero();
        while (actual != null) {
            System.out.println(((MiembroUniversidad) actual.dato).obtenerInformacionCompleta());
            actual = actual.siguiente;
        }
    }

    public static void ordenarEstudiantesPorApellido(Estudiante[] estudiantes) {
        int n = estudiantes.length;
        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < n; j++) {
                if (estudiantes[j].getApellido().compareTo(estudiantes[indiceMinimo].getApellido()) < 0) {
                    indiceMinimo = j;
                }
            }
            Estudiante temp = estudiantes[i];
            estudiantes[i] = estudiantes[indiceMinimo];
            estudiantes[indiceMinimo] = temp;
        }
    }

    public static int busquedaBinariaEstudiantes(Estudiante[] estudiantes, String apellido) {
        int i = 0;
        int d = estudiantes.length - 1;

        while (i <= d) {
            int m = (i + d) / 2;
            int comp = estudiantes[m].getApellido().compareToIgnoreCase(apellido);

            if (comp == 0) return m;
            else if (comp < 0) i = m + 1;
            else d = m - 1;
        }
        return -1;
    }

    public void cambiarNota(Materia materia, double nuevaNota, String docEstudiante) {
        double notaAnterior = materia.getNota();
        
        CambioNota cambio = new CambioNota(docEstudiante, materia.getNombre(), notaAnterior, nuevaNota);
        historial.registrarCambio(cambio);
        
        System.out.println(">> Nota actualizada de " + notaAnterior + " a " + nuevaNota);
    }

    public void deshacerCambioNota() {
        CambioNota cambio = historial.deshacerUltimoCambio();
        if (cambio != null) {
            System.out.println("<< DESHACIENDO: Restaurando nota a " + cambio.getNotaAnterior());
        }
    }

    public void nuevaInscripcion(Estudiante e, Materia m) {
        gestorInscripciones.agregarSolicitud(new SolicitudInscripcion(e, m));
    }

    public void procesarInscripciones() {
        System.out.println("\n--- Procesando Cola de Inscripciones ---");
        gestorInscripciones.procesarTodoRecursivo();
    }
}