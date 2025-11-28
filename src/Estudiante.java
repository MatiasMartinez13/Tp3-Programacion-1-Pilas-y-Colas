public class Estudiante extends Persona implements MiembroUniversidad {

    private String carrera;
    private double promedio;
    private ListaEnlazada materias;

    public Estudiante(String nombre, String apellido, int edad, String documento, String carrera, Materia[] materiasIniciales) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.materias = new ListaEnlazada();

        if (materiasIniciales != null) {
            for (Materia m : materiasIniciales) materias.agregar(m);
        }

        this.promedio = calcularPromedioIterativo();
    }

    public double calcularPromedioIterativo() {
        Nodo actual = materias.getPrimero();
        if (actual == null) return 0;

        double suma = 0;
        int contador = 0;

        while (actual != null) {
            Materia m = (Materia) actual.dato;
            suma += m.getNota();
            contador++;
            actual = actual.siguiente;
        }

        return contador == 0 ? 0 : suma / contador;
    }

    public static double calcularPromedioRecursivo(Nodo actual, int contador, double suma) {
        if (actual == null) return contador == 0 ? 0 : suma / contador;

        Materia m = (Materia) actual.dato;
        return calcularPromedioRecursivo(actual.siguiente, contador + 1, suma + m.getNota());
    }

    @Override
    public String obtenerRol() {
        return "Estudiante";
    }

    @Override
    public String obtenerInformacionCompleta() {
        return toString();
    }

    @Override
    public String toString() {
        return "Estudiante: " + super.toString() + ", Carrera: " + carrera + ", Promedio: " + promedio;
    }
}
