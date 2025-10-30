/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animales;

/**
 *
 * @author gast-n
 */
public class Gato extends Animal {
    String nombre;

    public Gato(String nombre) {
        this.nombre = nombre;
    }
    
    
    @Override
    public String hacerSonido() {
        return "miau";
    }
    
}
