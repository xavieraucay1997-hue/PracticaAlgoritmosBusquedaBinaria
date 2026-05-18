import models.Persona;
import java.util.Scanner;
import controllers.BusquedaBinaria;
import controllers.SortPersona;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese la cantidad de personas: ");
        int cantidad = teclado.nextInt();
        teclado.nextLine();

        Persona[] personas = new Persona[cantidad];
        for (int i = 0; i < cantidad; i++){
            System.out.println("Ingrese Nombre: ");
            String nombre = teclado.nextLine();
            int edad;
            do{
                System.out.println("Edad: ");
                edad = teclado.nextInt();
                teclado.nextLine();

                if (edad < 0 ){
                    System.out.println("La edad no puede ser negativa");

                }
            } while (edad < 0);
            personas[i] = new Persona(nombre, edad);

        }

        SortPersona ordenar = new SortPersona();
        ordenar.sortByEdad(personas);

        System.out.println("Ingrese la edad a buscar: ");
        int edadBuscada = teclado.nextInt(); 
        System.out.println();

        BusquedaBinaria busqueda = new BusquedaBinaria();
        Persona encontrada = busqueda.buscar(personas, edadBuscada);
        if (encontrada != null) {
            System.out.println("La persona con la edad " + edadBuscada + " es " + encontrada.getNombre() );
            System.out.println();
        } else {
            System.out.println("Persona no encontrada");

        }
        teclado.close();

    }
}
