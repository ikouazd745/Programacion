/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package is.testpersona;

import java.util.Scanner;

/**
 *
 * @author usuariom
 */
// crear un metodo en persona que se llame comer, si come carne , engorda 1 kg, si come ensalada engorda 0,5kg
//si toma zumo, engorda 0,3
public class TestPersona {
    static Scanner keyb = new Scanner(System.in);
//creamos una clase persona con mombre, altura, peso y edad(no se permiten +120 ni >0)
//el constructory los getter y setter y en el main creamos dos personas 
    public static void main(String[] args) {
//        System.out.println("Introduzca los datos de la primera persona");
//Persona primeraPersona = rellenarPersona();
//Scanner keyb = new Scanner(System.in);
//System.out.println("ahora vamos con los datos de la segunda persona");
//Persona segundaPersona = rellenarPersona();
//primeraPersona.setNombre("islem");
//        System.out.println(primeraPersona.getNombre());
//        segundaPersona.setEdad(120);
//        System.out.println(segundaPersona.getEdad());
//        System.out.println(primeraPersona.toString());
//        System.out.println(segundaPersona.toString());
//        
Persona mohamed = new Persona("Mohamed");
Persona Mayor = new Persona(18);
        System.out.println(mohamed.toString());
        System.out.println(Mayor.toString());

    }
 public static Persona rellenarPersona(){
     Scanner keyb = new Scanner(System.in);
        System.out.println("Introduce el nombre de la persona");
        String nombre = keyb.nextLine();
        System.out.println("Introduce la altura de la persona");
        float altura = keyb.nextFloat();       
        System.out.println("Introduce el peso de la persona");
        float peso = keyb.nextFloat();
        System.out.println("Introduce la edad de la persona");
        int edad = keyb.nextInt();
        return new Persona(nombre, altura, peso, edad);
    }
}
