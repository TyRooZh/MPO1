package ListaEnlazadaDoble;

public class Main {
    public static void main(String[] args) {

        Nodo a = new Nodo(3);
        Nodo b = new Nodo(8);
        Nodo c = new Nodo(5);
        Nodo d = new Nodo(2);
        Nodo cabeza = a;
        Nodo cola = d;
        a.siguiente = b;
        b.siguiente = c;
        b.anterior = a;
        c.anterior = b;
        c.siguiente = d;
        d.anterior = c;

        for (Nodo n = cabeza; n!= null; n=n.siguiente) {
            System.out.println((n.dato + ""));
        }

        for (Nodo n = cola; n != null; n = n.anterior) {
            System.out.println(n.dato + "");
        }

    }
}
