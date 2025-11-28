public class ListaEnlazada {
    private Nodo primero;

    public ListaEnlazada() {
        this.primero = null;
    }

    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (primero == null) {
            primero = nuevo;
        } else {
            Nodo actual = primero;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }
    public void agregarAlInicio(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = primero;
        primero = nuevo;
    }

    public Object eliminarInicio() {
        if (primero == null) return null;
        Object dato = primero.dato;
        primero = primero.siguiente;
        return dato;
    }

    public boolean esVacia() {
        return primero == null;
    }

    public Nodo getPrimero() {
        return primero;
    }
    
}