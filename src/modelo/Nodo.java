package modelo;

public class Nodo {
    // Atributos
    private String dato;
    private Nodo siguiente;

    // Constructor
    public Nodo(String dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    // Getters y Setters
    public String getDato() {
        return dato;
    }

    public void setDato(String dato) {
        this.dato = dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}