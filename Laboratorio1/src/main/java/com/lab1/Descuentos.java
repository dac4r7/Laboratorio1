package com.lab1;

public class Descuentos {
    
    private double jubilacion=0.11;
    private double pami=0.03;
    private double obrasocial=0.03;
    private double cuotasindical=0.02;
    private double totaldescuentos;

    public Descuentos() {
      //calculamos todo el descuento con los datos por defecto  
        this.totaldescuentos = this.jubilacion + this.pami + this.obrasocial + this.cuotasindical;
    }

    private void setTotaldescuentos(double totaldescuentos) {
        this.totaldescuentos = totaldescuentos;
    }

    public double getTotaldescuentos() {
        return totaldescuentos;
    }

    public double getJubilacion() {
        return jubilacion;
    }

    public void setJubilacion(float jubilacion) {
        this.setTotaldescuentos(this.getTotaldescuentos()-this.jubilacion + jubilacion); //se actualiza total descuentos  
        this.jubilacion = jubilacion;
    }

    public double getPami() {
        return pami;
    }

    public void setPami(float pami) {
         this.setTotaldescuentos(this.getTotaldescuentos()-this.pami + pami); //se actualiza total descuentos  
         this.pami = pami;
    }

    public double getObraSocial() {
        return obrasocial;
    }

    public void setObraSocial(float obrasocial) {
      this.setTotaldescuentos(this.getTotaldescuentos()-this.obrasocial + obrasocial); //se actualiza total descuentos  
      this.obrasocial = obrasocial;
    }

    public double getCuotaSindical() {
        return cuotasindical;
    }

    public void setCuotaSindical(float cuotasindical) {
      this.setTotaldescuentos(this.getTotaldescuentos()-this.cuotasindical + cuotasindical); //se actualiza total descuentos  
      this.cuotasindical = cuotasindical;
    }

}
