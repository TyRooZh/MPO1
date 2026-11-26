import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {

        int[] num = {1,2,3,4};
        // indice   [0,1,2,3]
        // longitud fija -> 4

        ArrayList<String> tareas = new ArrayList<>();

        // String [] tareas = {};
        tareas.add("Preparar reunión");
        // String [] tareas = {Preparar reunión};
        tareas.add("Revisar código");
        // String [] tareas = {Preparar reunión, Revisar código};
        tareas.add(1, "Ejecutar pruebas");
        // String [] tareas = {Preparar reunión, Ejecutar pruebas, Revisar código};
        tareas.add("Adios");
        // String [] tareas = {Preparar reunión, Ejecutar pruebas, Revisar código, Adios};

        boolean vacio = tareas.isEmpty();
        System.out.println(vacio);

        boolean vacio2 = tareas.contains("Adios");
        System.out.println(vacio2);

        tareas.sort(Comparator.naturalOrder());
        System.out.println(tareas);

        for (String item : tareas) {
            System.out.println(item);
        }

        System.out.println(tareas.get(0));
        System.out.println(tareas.size());
    }
}
