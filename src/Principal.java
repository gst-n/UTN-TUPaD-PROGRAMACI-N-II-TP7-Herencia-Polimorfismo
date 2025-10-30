
import Animales.Animal;
import Animales.Gato;
import Animales.Perro;
import Animales.Vaca;
import Empleados.Empleado;
import Empleados.EmpleadoPlanta;
import Empleados.EmpleadoTemporal;
import figuras.Circulo;
import figuras.Figura;
import figuras.Rectangulo;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author gast-n
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

//----------------------1----------------------        
//        Auto auto1 = new Auto(5);
//        auto1.setMarca("Mercedes Benz");
//        auto1.setModelo("GTR-AMG-1");
//        System.out.println(auto1.mostrarInfo());
//----------------------2----------------------
//    ArrayList<Figura> listaFiguras = new ArrayList<>();
//    listaFiguras.add(new Circulo("Circulo", 12.9));
//    listaFiguras.add(new Rectangulo("Rectangulo", 10, 12));
//    listaFiguras.add(new Circulo("Ovalo", 4.4));
//    listaFiguras.add(new Rectangulo("Rectangulo", 11, 15));
//    
//    
//    for (Figura item : listaFiguras) {
//        System.out.println("El area de la figura es: "+item.calcularArea());
//    }
//----------------------3----------------------
//        ArrayList<Empleados.Empleado> listaEmpleados = new ArrayList<>();
//        listaEmpleados.add(new EmpleadoPlanta("Juan", 53));
//        listaEmpleados.add(new EmpleadoTemporal("Joselo", 42));
//        listaEmpleados.add(new EmpleadoTemporal("Jazmin", 22));
//        listaEmpleados.add(new EmpleadoPlanta("Miguel", 34));
//        listaEmpleados.add(new EmpleadoTemporal("Juanchi", 22));
//        listaEmpleados.add(new EmpleadoTemporal("Yamila", 12));
//        listaEmpleados.add(new EmpleadoPlanta("Nicoll", 36));
//        
//        
//        for (Empleado empleado : listaEmpleados) {
//            if(empleado instanceof EmpleadoTemporal){
//                System.out.println("El empleado es Temporal. "+ "Su sueldo es: "+ empleado.calcularSueldo());
//            }else{
//                System.out.println("El empleado es Planta. "+"Su sueldo es: "+ empleado.calcularSueldo());
//            }
//            
//        }

        ArrayList<Animales.Animal> listaAnimales  = new ArrayList<>();
        listaAnimales.add(new Perro("Perro"));
        listaAnimales.add(new Gato("Perro"));
        listaAnimales.add(new Vaca("Perro"));
        listaAnimales.add(new Vaca("Perro"));
        listaAnimales.add(new Gato("Perro"));
        listaAnimales.add(new Perro("Perro"));
        listaAnimales.add(new Gato("Perro"));
        
        for (Animal lista : listaAnimales) {
            System.out.println("El animal hace: "+lista.hacerSonido());
            
        }

    

    }
    
}
