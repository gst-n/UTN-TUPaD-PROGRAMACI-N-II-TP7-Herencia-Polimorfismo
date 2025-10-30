/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Empleados;

/**
 *
 * @author gast-n
 */
public class EmpleadoTemporal extends Empleado {
    String nombre;
    int cantidadHorasTrabajadas;
    final double PRECIO_HORA = 1700.0;

    public EmpleadoTemporal(String nombre, int cantidadHorasTrabajadas) {
        this.nombre = nombre;
        this.cantidadHorasTrabajadas = cantidadHorasTrabajadas;
    }
    
    
    
    @Override
    public double calcularSueldo(){
    return this.cantidadHorasTrabajadas*PRECIO_HORA;
    }
    
}
