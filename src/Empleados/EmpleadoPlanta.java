/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Empleados;

/**
 *
 * @author gast-n
 */
public class EmpleadoPlanta extends Empleado {
    String nombre;
    int cantidadHorasTrabajadas;
    final double PRECIO_HORA = 2000.0;

    public EmpleadoPlanta(String nombre, int cantHoras) {
        this.nombre = nombre;
        this.cantidadHorasTrabajadas = cantHoras;
    }
    
    
    @Override
    public double calcularSueldo(){
        return this.cantidadHorasTrabajadas*PRECIO_HORA;
    }
    
}
