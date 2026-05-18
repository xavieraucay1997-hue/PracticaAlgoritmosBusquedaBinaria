package controllers;
import models.Persona;
public class SortPersona {

    public void sortByEdad(Persona[] personas ) { 
        for(int i = 1; i < personas.length; i ++ ) { 
            Persona aux = personas[i];
            int j = i - 1;
            while (j >= 0 &&
                personas[j].getEdad() > aux.getEdad()) {
            personas [j + 1] = personas[j];
            j--;
        
        }

        personas[j + 1] = aux; 

        }
    }
    
}
