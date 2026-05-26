/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
public class Main {
   public static void main(String[] args) {
   
       Usuario usuario1 = new Usuario();
       
       usuario1.nombre= "Juan";
       usuario1.apellido="Salas";
       usuario1.edad=14;
       
       
          Vehiculo vehiculo1 = new Vehiculo();
          
          vehiculo1.tipo="motocicleta";
          vehiculo1.marca="Daytona";
          vehiculo1.color="Rojo";
          
       
       System.out.println("Hola"+ " " +usuario1.nombre+ " " +usuario1.apellido+" "+"de tipo de vehiculo"+" "+
               vehiculo1.tipo+" " +"de color"+" "+vehiculo1.color+" "+"y marca"+" "+vehiculo1.marca);
    
}

    
}   

  