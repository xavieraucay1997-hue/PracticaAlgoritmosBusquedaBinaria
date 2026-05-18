package controllers;

import models.Persona;

public class BusquedaBinaria {
    public Persona buscar(Persona[] personas, int edadBuscada) {
        int bajo = 0;
        int alto = personas.length - 1;

        while (bajo <= alto) { 
            int centro = (bajo + alto ) / 2;
            for (int k = bajo; k <= alto; k++) {
                System.out.print(personas[k].getEdad());
                if (k < alto) {
                    System.out.print(" | ");
                }
            }
            System.out.println();

            System.out.println("Bajo : " + bajo + " alto = " + alto + " centro = " + centro
                + " Valor centro = " + personas[centro].getEdad()
             );
             if (personas[centro].getEdad() == edadBuscada) {
                System.out.println("--->Encontrado");
                return personas[centro];
             }
             if (edadBuscada < personas[centro].getEdad()){
                System.out.println("--> Izquierda");
                alto = centro - 1;

            } else {
                System.out.println("--> Derecha");
                bajo = centro + 1;

            }
        }
        return null;
    }
    
    
}
