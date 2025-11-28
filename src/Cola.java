public class Cola {
    private ListaEnlazada lista;

    public Cola() {
        this.lista = new ListaEnlazada();
    }

    public void encolar(Object dato) {
        lista.agregar(dato); 
    }

    public Object desencolar() {
        return lista.eliminarInicio();
    }

    public Object frente() {
        return lista.esVacia() ? null : lista.getPrimero().dato;
    }

    public boolean esVacia() {
        return lista.esVacia();
    }
}