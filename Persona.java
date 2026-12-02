/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package is.testpersona;
//creamos una clase persona con mombre, altura, peso y edad(no se permiten +120 ni >0)
//el constructory los getter y setter y en el main creamos dos personas 

import java.util.Scanner;

/**
 *
 * @author usuariom
 */
// nacionaliodad enum y asignaturas array de string
enum COMER {
    CARNE, ENSALADA, ZUMO
}
public class Persona {
    static Scanner keyb= new Scanner(System.in);
    //ATRIBUTOS
    private String nombre;
    private float altura;
    private float peso;
    private int edad;
    //metodos
    //metodo constructor 
    public Persona(String miNombre, float miAltura, float miPeso, int edad){
         nombre = miNombre;
         altura= miAltura;
         peso = miPeso;
        this.edad = edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public void setPeso(float peso) {
        this.peso = peso;
        
    }
    
    //sobrecarga de metodos
    //Un numero se puede llamar igual a otro siempre y cuando cambie o bien 
    //el numero de parametros o el tipo
    public Persona (String nombre){
        this.nombre = nombre;
        
    }
    public Persona (int edad){
        this.edad = edad;
    }

    public void setEdad(int edad) {
        if(edad>120||edad<0){
            System.out.println("El rango de edad esta entre los 0 y 120 años(no incluids)"
                    + "vuelva a introducirla");  
        }else{
        this.edad = edad;
    }
    }

    public String getNombre() {
        return nombre;
    }

    public float getAltura() {
        return altura;
    }

    public float getPeso() {
        return peso;
    }

    public int getEdad() {
        return edad;
    }
   
   
    @Override
    public String toString(){
        return "nombre: "+nombre+ "\n"
               + ", Altura: "+altura+"\n"
               + ", Peso: "+peso+"\n"
               + ", Edad: "+ edad;
    }
}
