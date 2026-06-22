package modelo;

public class Pila {
    private Nodo Top;

    // Constructor
    public Pila() {
    }

    // Getters y Setters
    public Nodo getTop() {
        return Top;
    }

    public void setTop(Nodo Top) {
        this.Top = Top;
    }

    // Operaciones
    public void ingresar(String dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(Top);
        Top = nuevo;
    }

    public String extraer() {
        if (estaVacia()) {
            throw new RuntimeException("La pila está vacía.");
        }
        String valor = Top.getDato();
        Top = Top.getSiguiente();
        return valor;
    }

    public String visualizarTop() {
        if (estaVacia()) {
            throw new RuntimeException("La pila está vacía.");
        }
        return Top.getDato();
    }

    public boolean estaVacia() {
        return Top == null;
    }
}