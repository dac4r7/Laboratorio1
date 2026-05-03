/*

Clase Empleado

 */
package com.lab1;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Alumno
 */
public abstract class Empleados {
    // datos del empleado
    int legajo;
    String nombre;
    String apellido;
    Date fechanacimiento;
    String direccion;
    String telefono;
    String email;
    Descuentos descuentos; //heredada a clases hijas para sus descuentos
    SimpleDateFormat fechaformateada;  //para retornar la fecha como un String en lugar de un Date
    
    public Empleados() {
    }

    public Empleados(int legajo, String nombre, String apellido, Date fechanacimiento, 
                       String direccion, String telefono, String email) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechanacimiento = fechanacimiento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.descuentos = new Descuentos();
        fechaformateada = new SimpleDateFormat("dd-MM-yyyy");
    }
    //Sobreescritas en sus clases hijas
    public abstract double calcularSueldoBruto();
   
    
    public abstract double calcularSueldoNeto();

    public int getLegajo() {
        return legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getFechanacimiento() {
        //devolvemos un String en lugar de un Date
        return fechaformateada.format(fechanacimiento);
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }
    
    
    
    
}
