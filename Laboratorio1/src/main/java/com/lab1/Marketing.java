/*
Empleados <-- Marketing
 */
package com.lab1;

import java.util.Date;

/**
 *
 * @author Alumno
 */


public class Marketing extends Empleados{
    
    private Horarios horario; //tipo enum para definir los dos horarios
    
    private double sueldofijo = 50000.0;
    
    public Marketing(){
        
    }

    public Marketing(Horarios horario, int legajo, String nombre, String apellido, Date fechanacimiento,
                     String direccion, String telefono, String email) {
        
        super(legajo, nombre, apellido, fechanacimiento, direccion, telefono, email);
        this.horario = horario;
    }
     
    @Override
    public double calcularSueldoBruto() {
    return sueldofijo;
    }

    @Override
    public double calcularSueldoNeto() {
     return calcularSueldoBruto() * (1- this.descuentos.getTotaldescuentos());
    }

    public Horarios getHorario() {
        return horario;
    }

    public void setHorario(Horarios horario) {
        this.horario = horario;
    }
    
    
}
