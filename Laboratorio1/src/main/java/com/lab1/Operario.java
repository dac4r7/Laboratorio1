/*
 
Empleados <-- Operario

 */
package com.lab1;

import java.util.Date;

/**
 *
 * @author Diego Adrian Cesarin
 */
public class Operario extends Empleados {

    private String area;
    private String puesto;
    private int horastrabajadas;
    private double valorhora = 120.0;
    
    public Operario(){
        
    }

    public Operario(String area, String puesto, int horastrabajadas, int legajo, String nombre,
                     String apellido, Date fechanacimiento, String direccion, String telefono, String email) {
        super(legajo, nombre, apellido, fechanacimiento, direccion, telefono, email);
        this.area = area;
        this.puesto = puesto;
        this.horastrabajadas = horastrabajadas;
        
    }

    
    @Override
    public double calcularSueldoBruto() {
        return horastrabajadas*valorhora;
        }

    @Override
    public double calcularSueldoNeto() {
        
         return calcularSueldoBruto() * (1- this.descuentos.getTotaldescuentos());
    }

    public String getArea() {
        return area;
    }

     public String getPuesto() {
        return puesto;
    }

    public int getHorastrabajadas() {
        return horastrabajadas;
    }

     public double getValorhora() {
        return valorhora;
    }

}
