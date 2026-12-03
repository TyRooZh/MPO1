package ListaEnlazadaDoble;

public class Nodo {

    int dato;
    Nodo anterior; // flecha hacia atras
    Nodo siguiente; // flecha hacia atras

    public Nodo(int dato) {
        this.dato = dato;
    }
}
