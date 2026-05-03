/*

ENUNCIADO
La empresa MEG Insumos S.A. solicita el desarrollo de una aplicación para que el contador pueda liquidar los sueldos cada mes.

La empresa tiene diferentes tipos de empleados, a saber, 10 operarios, 2 encargados del marketing, posicionamiento web y en 
redes sociales, y 3 vendedores.

Cada empleado cumple diferentes cargas horarias, responsabilidades y por ende tiene diferencias en sus sueldos.

Los operarios tienen un valor fijo por hora, se registran sus horas trabajadas en el mes y se les paga por ellas.

Los empleados de marketing tienen un sueldo fijo.

Los vendedores tienen un sueldo fijo base y una comisión del 0,2% del total de ventas del mes.

La aplicación debe permitir cargar cada empleado con sus datos (legajo, apellido, nombre, fecha nacimiento, teléfono,
dirección y mail), para los operarios se deberá registrar área, puesto, horas trabajadas y el valor por hora que es $120.
Para los empleados de marketing se registrara horario (ya que uno trabaja de 7am a 3pm y el otro de 1pm a 9pm),
siendo su sueldo bruto fijo de $50000. Para los vendedores se registrara su medio de venta (presencial, web,
telefónico) y la suma de las ventas del mes, su sueldo base es de $30000.

La aplicación también permitirá mostrar toda la información registrada y realizar el calculo del sueldo neto para cada
empleado aplicando los descuentos correspondientes (Jubilación 11%, PAMI 3%, Obra Social 3%, Cuota sindical 2%)
para luego mostrarlo.


 */

package com.lab1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author Diego Adrian Cesarin
 */
public class main {

    public static void main(String[] args) throws ParseException {
        Scanner dato = new Scanner(System.in);
        int opcion=1;
        boolean datoscargados = false;  //queda en TRUE cuando se cargaron datos de los Empleados
        Operario []operarios = new Operario[10]; 
        Marketing []marketing = new Marketing[2];
        Vendedor []vendedor = new Vendedor[3];
     //   SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    //   Date fechaHardcodeada = sdf.parse("25/12/2023"); 
        
        while(opcion > 0 && opcion <4){
           
            System.out.println("******  INGRESE UNA OPCION   *******"); 
            System.out.println("1. Cargar datos ejemplo(Automatica) de empleados");
            System.out.println("2. Cargar manualmente ");
            System.out.println("3. Mostrar Datos y Calcular sueldos");                      
            System.out.println("4. Salir \n");
            opcion = dato.nextInt();
            
            switch(opcion){
                case 1:   cargaAuto(operarios , marketing , vendedor);
                          datoscargados = true;
                    break;
                case 2:   cargaManual(operarios , marketing , vendedor);
                          datoscargados = true;
                    break;
                case 3: if(datoscargados){                
                        mostrarDatos(operarios , marketing , vendedor);
                       }else {System.out.println("No hay datos que mostrar , cargar datos.");}
                    break;
                case 4:
                    System.out.println("Saliendo del programa. ...");
                    break;
            }
        }       
    }
                                                                //la exception creada por la conversion de fecha a tipo Date
    public static void cargaAuto(Empleados []o ,Empleados []m , Empleados []v) throws ParseException{
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");  //sdf.parse devuelve un objeto tipo Date
        
       //Se crean todos los operarios
       o[0] = new Operario("Ingresos", "Logistica", 40, 5001, "Marisa", "Ibanez", sdf.parse("25/12/2000") , "Francia 4033 dpt2", "1143786544", "mari@mail.com");
       o[1] = new Operario("Ingresos", "Logistica", 40, 5002, "Pedro", "Alcantara", sdf.parse("08/02/1995") , "Corrientes 6203 dpt5d", "1165499333", "alcpedro@mail.com");
       o[2] = new Operario("Produccion", "Armado", 40, 5014, "Ignacio", "Correa", sdf.parse("12/09/1992") , "Valle 522 1piso", "1188754456", "nacho92@mail.com");
       o[3] = new Operario("Produccion", "Armado", 40, 5012, "Malena", "Villa", sdf.parse("07/03/1999") , "Las Rosas 729 ", "1123455668", "vilena@mail.com");
       o[4] = new Operario("Produccion", "Armado", 40, 5012, "Mara", "Ramires", sdf.parse("08/011/1991") , "Las palmas 966 ", "1174438800", "mar1991@mail.com");
       o[5] = new Operario("Produccion", "Armado", 40, 5010, "Juan", "Motara", sdf.parse("06/11/1990") , "M Carranza 2234 1D ", "1134356035", "jmotara@mail.com");
       o[6] = new Operario("Oficinas", "Administracion", 44, 5008, "Marcela", "Cabanas", sdf.parse("03/01/1987") , "Juarez 1567 8A ", "1143354438", "marcelac@mail.com");
       o[7] = new Operario("Mantenimiento", "Taller", 44, 5003, "Sebastian", "Marin", sdf.parse("10/05/1984") , "Cerbantes 3014 PBA ", "1165042240", "sebasm84@mail.com");
       o[8] = new Operario("Despacho", "Logistica", 44, 5004, "Alberto", "Calzada", sdf.parse("15/05/1986") , "Cardinal 592 1erpiso ", "1132110069", "alber86@mail.com");
       o[9] = new Operario("Oficinas", "Contaduria", 40, 5009, "Karina", "Sanchez", sdf.parse("21/03/1985") , "Julian Alvarez 1192 PBB ", "1140036959", "karsan@mail.com");
      
       //Se crean los empleados de marketing
       m[0] = new Marketing(Horarios.horario1_9 , 4999, "Albaro","Ramires" ,sdf.parse("01/08/1976"),"E. Lopez 4431 nro4", "1149443320","albaroRam@mail.com"  );
       m[1] = new Marketing(Horarios.horario7_15 , 5000, "Clara","Fernandez" ,sdf.parse("04/12/1979"),"Medrano 5402 5A", "1164443558","clar79@mail.com"  );
 
       //Se crean los vendedores
       v[0] = new Vendedor( Mediodeventa.web,28,4998, "Marcela","Concaban", sdf.parse("09/04/1978"),"Viel 889 dpto3" ,"1139904844", "concabanm@mail.com" );
       v[1] = new Vendedor( Mediodeventa.telefonico,25,5006, "Veronica","Olaya", sdf.parse("16/03/1980"),"Montaneses 904 dpto2" ,"1112344554", "veroo@mail.com" );
       v[2] = new Vendedor( Mediodeventa.presencial,29,5005, "Ricardo","Galvan", sdf.parse("28/10/1982"),"Lavalle 339 dpto4D" ,"1159444660", "rg1982@mail.com" );
             
       }
    
    public static void cargaManual(Operario []o ,Marketing []m , Vendedor []v){
        
        for( Operario e : o){
            
        }  
        for( Marketing e : m){
           
            //para el caso del horario de trabajo , pediria seleccionar un numero ej
             // System.out.println("Seleccionar horario laboral");
             // System.out.println("1.horario7_15   2.horario1_9");
             // opcion = seleccion.nextInt();
             // if( opcion =1)
             //e.setHorario(Horarios.horario1_9); else if(opcion=2){setHorario(Horarios.horario7_15);}
             
        }  
        for( Vendedor e : v){
            //para cargar el medio de ventas similar a arriba
        }   
        
    }
    
    public static void mostrarDatos(Operario []o ,Marketing []m , Vendedor []v){
        
    for(Operario e : o){
        System.out.println("Empleado : " + e.getNombre() + " " + e.getApellido() + "\n" + "Legajo : "+ e.getLegajo()
                            + "  Fecha de nacimiento : " + e.getFechanacimiento() +"\nTelefono : " + e.getTelefono() +
                            "  Direccion : " + e.getDireccion() + "  Email : " + e.getEmail() + "\n Area: "+ e.getArea()+
                            "  Puesto : "+e.getPuesto()+ "  Horas : "+ e.getHorastrabajadas() + "  ValorHora : "+ e.getValorhora() 
                            +"\n  Sueldo bruto : $" + (int)e.calcularSueldoBruto() +" Descuentos : $"+
                            (int)(e.descuentos.getTotaldescuentos()*e.calcularSueldoBruto()) +"   Sueldo neto : $" + (int)e.calcularSueldoNeto());
        System.out.println("----------------------------------------------------------------------------");
    }
    for(Marketing e : m){
      System.out.println("Empleado : " + e.getNombre() + " " + e.getApellido() + "\n" + "Legajo : "+ e.getLegajo()
                            + "  Fecha de nacimiento : " + e.getFechanacimiento() +"\nTelefono : " + e.getTelefono() +
                            "  Direccion : " + e.getDireccion() + "  Email : " + e.getEmail() +  "\n Horario de trabajo : "+ 
                            e.getHorario().toString() +"  Sueldo bruto : $" + (int)e.calcularSueldoBruto() + " Descuentos : $"+
                           (int)(e.descuentos.getTotaldescuentos()*e.calcularSueldoBruto()) + " Sueldo neto : $" + (int)e.calcularSueldoNeto() );            
     System.out.println("----------------------------------------------------------------------------");
    }
    for(Vendedor e : v){
      System.out.println("Empleado : " + e.getNombre() + " " + e.getApellido() + "\n" + "Legajo : "+ e.getLegajo()
                            + "  Fecha de nacimiento : " + e.getFechanacimiento() +"\nTelefono : " + e.getTelefono() +
                            "  Direccion : " + e.getDireccion() + "  Email : " + e.getEmail() +  "\n  Sueldo base : $"+
                            e.getSueldoBase() + "   Total de ventas en el mes : "+ e.getTotalventasMes() + 
                            "\nMedio de Ventas : "+  e.getMediodeventa().toString() +  "\n  Sueldo bruto : $" +
                            (int)e.calcularSueldoBruto() +" Descuentos : $"+ (int)(e.descuentos.getTotaldescuentos()*e.calcularSueldoBruto())
                             +"   Sueldo neto : $" + (int)e.calcularSueldoNeto() );            
     System.out.println("----------------------------------------------------------------------------");
    }
    
   }
    
}
