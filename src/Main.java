public class Main {
    public static void main(String[] args) {
        // ... (Creación de profesores y materias del código original) ...
        Profesor prof1 = new Profesor("Fernando", "Rosales", 45, "10223344", "Matemática", 20);
        Materia mat1 = new Materia("Matemática I", 7.5, prof1);
        Materia mat2 = new Materia("Programación", 9.0, prof1); // Usamos prof1 para simplificar
        Estudiante e1 = new Estudiante("Changuito", "Zeballos", 23, "44123777", "Futbolista", null);

        Universidad u = new Universidad();
        u.agregarMiembro(e1);

        System.out.println("=== PRUEBA DE PILA (Historial de Notas) ===");
        // 1. Cambiamos una nota
        u.cambiarNota(mat1, 8.0, e1.getDocumento());
        // 2. Cambiamos otra nota (o la misma de nuevo)
        u.cambiarNota(mat1, 10.0, e1.getDocumento());
        
        System.out.println("\n--- Intentando Deshacer ---");
        u.deshacerCambioNota(); // Debería volver a 8.0
        u.deshacerCambioNota(); // Debería volver a 7.5

        System.out.println("\n=== PRUEBA DE COLA (Inscripciones) ===");
        Estudiante e2 = new Estudiante("Matias", "Martinez", 21, "46181237", "Sistemas", null);
        
        // Llegan solicitudes (Orden de llegada)
        u.nuevaInscripcion(e1, mat2);
        u.nuevaInscripcion(e2, mat1);
        
        // Procesamos
        u.procesarInscripciones();
    }
}