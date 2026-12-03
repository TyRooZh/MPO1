package ListaEnlazadaSimple;

public class Main {

    public static void main(String[] args) {
        Nodo a = new Nodo(3);
        Nodo b = new Nodo(8);
        Nodo c = new Nodo(5);
        Nodo d = new Nodo(2);
        a.siguiente = b;
        b.siguiente = c;
        c.siguiente = d;
        Nodo cabeza = a;

        // Contruir 3 -> 8 -> 5 -> 2

        // Insertar el 7 entre el 8 -> 5

        Nodo anterior = cabeza.siguiente; // anterior = 2º nodo
        Nodo nuevo = new Nodo(7);
        nuevo.siguiente = anterior.siguiente; // la flecha 1 7 -> 5
        anterior.siguiente = nuevo;

        // Recorrer: seguir flechas hasta llegar a null

        Nodo actual = cabeza;

        while (actual!= null) {
            System.out.println(actual.dato);
            actual = actual.siguiente;

        }

    }
}
