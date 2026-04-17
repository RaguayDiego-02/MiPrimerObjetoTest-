package org.diegoraguay.system;

import org.diegoraguay.model.Perro; 
import org.diegoraguay.model.Gato; 

/**
 *
 * @author Diego Raguay
 */
public class Principal {
    public static void main(String[] args) {
        //System.out.println("Hola Mundo, este es mi primer objeto(aun no esta)");
        //Instancia de la clase Perro: new
        Perro manchas = new Perro();
        System.out.println("Nombre : " + manchas.getNombre() + ". ");
        manchas.setNombre("Manchas"); 
        System.out.println("Agregando nombre...");
        System.out.println("Nombre despues del set: " + manchas.getNombre() + ". ");
        
        System.out.println("Color : " + manchas.getColor() + ". ");
        manchas.setColor("Negro y Cafe"); 
        System.out.println("Agregando color...");
        System.out.println("Colores despues del set: " + manchas.getColor() + ". ");
        
        Gato felipe = new Gato();
        System.out.println("Nombre : " + felipe.getNombre() + ". ");
        felipe.setNombre("Felipe"); 
        System.out.println("Agregando nombre...");
        System.out.println("Nombre despues del set: " + felipe.getNombre() + ". ");
        
        System.out.println("Color : " + felipe.getColor() + ". ");
        felipe.setColor("Blanco"); 
        System.out.println("Agregando color...");
        System.out.println("Color despues del set: " + felipe.getColor() + ". ");
        
        
        System.out.println("El profe creo un nuevo perro por timepo yo no ");
                
    }
}
