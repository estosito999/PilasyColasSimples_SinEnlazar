
package cajeroautomatico;


import java.util.Date;

public class CuentaBancaria {
    private int nroCuenta;
    private double montoTrans;
    public String tipoTrans;
    public Date fecha;
    public String cliente;
    

    public CuentaBancaria(int nroCuenta, String cliente, double montoTrans, Date fecha, String tipoTrans) {
        this.nroCuenta = nroCuenta;
        this.cliente = cliente;
        this.montoTrans = montoTrans;
        this.fecha = fecha;
        this.tipoTrans = tipoTrans;
    }
    
    @Override
    public String toString() {
        return "CuentaBancaria [nroCuenta=" + nroCuenta + ", cliente=" + cliente + ", montoTrans=" + montoTrans
                + ", fecha=" + fecha + ", tipoTrans=" + tipoTrans + "]";
    }

    public int getNroCuenta() {
        return nroCuenta;
    }

    public void setNroCuenta(int nroCuenta) {
        this.nroCuenta = nroCuenta;
    }

    public double getMontoTrans() {
        return montoTrans;
    }

    public void setMontoTrans(double montoTrans) {
        this.montoTrans = montoTrans;
    }

    public String getTipoTrans() {
        return tipoTrans;
    }

    public void setTipoTrans(String tipoTrans) {
        this.tipoTrans = tipoTrans;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
    
}