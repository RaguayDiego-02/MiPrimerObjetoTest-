package org.diegoraguay.model;
public class Gato {
    private String nombre;
    private String color;    
    public Gato(String nombre, String color){
        this.nombre = nombre;
        this.color = color;
    }
    public Gato(){}
    public void Mauyar(){
        System.out.println("Mau maum mau");
    }
     //Getters y Setters
    public String getNombre(){
        return this.nombre;
    }
    public void setNombre(String nombre){
        //contraseña
        //verificador de sintaxis
        this.nombre = nombre;
    }
 
    public String getColor() {
        return color;
    }
 
    public void setColor(String color) {
        this.color = color;
    }

}