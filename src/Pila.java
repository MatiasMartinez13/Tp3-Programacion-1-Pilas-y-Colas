public class Pila {
    private ListaEnlazada lista;

    public Pila() {
        this.lista = new ListaEnlazada();
    }

    public void apilar(Object dato) {
        lista.agregarAlInicio(dato); 
    }

    public Object desapilar() {
        return lista.eliminarInicio();
    }

    public Object tope() {
        return lista.esVacia() ? null : lista.getPrimero().dato;
    }

    public boolean esVacia() {
        return lista.esVacia();
    }

    public int contarElementosRecursivo() {
        return contarRecursivoAux(lista.getPrimero());
    }

    private int contarRecursivoAux(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contarRecursivoAux(nodo.siguiente);
    }
}