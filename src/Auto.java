/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author gast-n
 */
public class Auto extends Vehiculo{
    int cantidadPuertas;

    public Auto(int cantidadPuertas) {
        this.cantidadPuertas = cantidadPuertas;
    }

    public String mostrarInfo(){
       return this.toString();         
    }

    @Override
    public String toString() {
        return super.mostrarInfo() + " Auto{" + "cantidadPuertas=" + cantidadPuertas + '}';
    }
    
    
}
