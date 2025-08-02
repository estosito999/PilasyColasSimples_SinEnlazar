package cajeroautomatico;

import java.util.Date;

public class CajeroAutomatico{

    // Atributos de CajeroAutomatico
    private String direccion;
    private int nroCajero;
    private String banco;
    private PilasCtas PC;
    private double monto;
    private Date fecha;

    // Constructor de CajeroAutomatico
    public CajeroAutomatico(String direccion, int nroCajero, String banco, double monto, Date fecha) {
        this.direccion = direccion;
        this.nroCajero = nroCajero;
        this.banco = banco;
        this.PC = new PilasCtas();
        this.monto = monto;
        this.fecha = fecha;
    }

    // Método para procesar una transacción
    public void procesarTransaccion(int nroCuenta, String nombreCliente, double montoTrans) {
        String tipoTrans = montoTrans > 0 ? "Deposito" : "Retiro";
        double montoAbs = Math.abs(montoTrans);
        CuentaBancaria cuenta = new CuentaBancaria(nroCuenta, nombreCliente, montoAbs, fecha, tipoTrans);
        PC.push(cuenta);
        monto += montoTrans;
        System.out.println("Procesando " + tipoTrans + " para cuenta " + nroCuenta + " por cantidad: " + montoAbs);
    }

    // Método para mostrar el estado del cajero automático
    public void mostrarEstado() {
        System.out.println("Estado del cajero automatico:");
        System.out.println("Direccion: " + direccion);
        System.out.println("Numero de cajero: " + nroCajero);
        System.out.println("Banco: " + banco);
        System.out.println("Monto actual: " + monto);
        System.out.println("Fecha: " + fecha);
        System.out.println("Transacciones:");
        mostrarCuentas();
    }

    // Método para mostrar las cuentas bancarias en la pila
    public void mostrarCuentas() {
        PilasCtas aux = new PilasCtas();
        while (!PC.estaVacia()) {
            CuentaBancaria cuenta = PC.pop();
            System.out.println(cuenta);
            aux.push(cuenta);
        }
        while (!aux.estaVacia()) {
            PC.push(aux.pop());
        }
    }

    // Método para eliminar cuentas bancarias por fecha
    public void eliminarCuentasPorFecha(Date fecha) {
        PilasCtas aux = new PilasCtas();
        while (!PC.estaVacia()) {
            CuentaBancaria cuenta = PC.pop();
            if (!cuenta.fecha.equals(fecha)) {
                aux.push(cuenta);
            }
        }
        while (!aux.estaVacia()) {
            PC.push(aux.pop());
        }
    }
    
    //Metodo MostrarRetiros
    public void mostrarRetiros(String nombreCliente) {
    PilasCtas aux = new PilasCtas();
    boolean encontrado = false;
    while (!PC.estaVacia()) {
        CuentaBancaria cuenta = PC.pop();
        if (cuenta.cliente.equals(nombreCliente) && cuenta.tipoTrans.equals("Retiro")) {
            System.out.println(cuenta);
            encontrado = true;
        }
        aux.push(cuenta);
    }
    while (!aux.estaVacia()) {
        PC.push(aux.pop());
    }
    if (!encontrado) {
        System.out.println("No se encontraron retiros para el cliente " + nombreCliente);
    }
}

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getNroCajero() {
        return nroCajero;
    }

    public void setNroCajero(int nroCajero) {
        this.nroCajero = nroCajero;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public PilasCtas getPC() {
        return PC;
    }

    public void setPC(PilasCtas PC) {
        this.PC = PC;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    
}