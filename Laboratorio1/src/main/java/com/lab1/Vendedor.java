/*

 Empleados <-- Vendedor

 */
package com.lab1;

import java.util.Date;

/**
 *
 * @author Diego Adrian Cesarin
 */


public class Vendedor extends Empleados{

    private Mediodeventa mediodeventa; //clase tipo enum para definir los tres medios de ventas

    private double totalventasMes ;
    private double sueldoBase = 30000.0;
    private double comision = 0.002;
   
    public Vendedor(){
        
        
    }

    public Vendedor(Mediodeventa mediodeventa, double totalventasMes, int legajo, String nombre,
                    String apellido, Date fechanacimiento, String direccion, String telefono, String email) {
        super(legajo, nombre, apellido, fechanacimiento, direccion, telefono, email);
        this.mediodeventa = mediodeventa;
        this.totalventasMes = totalventasMes;
    }
    
    
    @Override
    public double calcularSueldoBruto() {
    return (sueldoBase+ totalventasMes*comision);

    }

    @Override
    public double calcularSueldoNeto() {
      
     return calcularSueldoBruto() * (1- this.descuentos.getTotaldescuentos());
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public double getComision() {
        return comision;
    }
    
      public Mediodeventa getMediodeventa() {
        return mediodeventa;
    }

    public void setMediodeventa(Mediodeventa mediodeventa) {
        this.mediodeventa = mediodeventa;
    }

      
      
    public double getTotalventasMes() {
        return totalventasMes;
    }
    
}
