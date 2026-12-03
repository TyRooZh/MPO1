package ListaEnlazadaSimple;

public class Nodo {// <T> parametro de tipo generico


        int dato;
        Nodo siguiente; // va a ser la flecha: de entrada vale null -> significa que no apunta a nadie

        Nodo(int dato) {
            this.dato = dato;
        }

}
