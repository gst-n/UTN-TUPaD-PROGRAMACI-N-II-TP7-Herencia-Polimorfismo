/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuras;

/**
 *
 * @author gast-n
 */
public class Circulo extends Figura {
    String nombre;
    double radio;
  
    
    public Circulo(String nombre, double radio) {
    this.nombre = nombre;
    this.radio = radio;
    }
    
    public Circulo() {
    }

    @Override
    public double calcularArea() {
        return 2*Math.PI*radio;
    }
}
