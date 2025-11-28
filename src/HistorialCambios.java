public class HistorialCambios {
    private Pila historial;

    public HistorialCambios() {
        this.historial = new Pila();
    }

    public void registrarCambio(CambioNota cambio) {
        historial.apilar(cambio);
        System.out.println("Historial registrado: " + cambio);
    }

    public CambioNota deshacerUltimoCambio() {
        if (historial.esVacia()) {
            System.out.println("No hay cambios para deshacer.");
            return null;
        }
        return (CambioNota) historial.desapilar();
    }
    
    public int cantidadCambios() {
        return historial.contarElementosRecursivo();
    }
}