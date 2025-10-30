/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuras;

/**
 *
 * @author gast-n
 */
public class Rectangulo extends Figura {
    String nombre;
    double base;
    double altura;

    public Rectangulo(String nombre, double base, double altura) {
        this.nombre = nombre;
        this.base = base;
        this.altura = altura;
    }
    

    @Override
    public double calcularArea() {
        return base*altura;
    }
    
}
