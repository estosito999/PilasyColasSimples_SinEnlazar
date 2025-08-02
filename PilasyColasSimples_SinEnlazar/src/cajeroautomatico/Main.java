
package cajeroautomatico;



import java.util.Date;

public class Main {
    // Ejemplo de uso
    public static void main(String[] args) {
        CajeroAutomatico cajero = new CajeroAutomatico("Av. Principal 123", 1,
                "Banco Nacional", 10000, new Date());

        cajero.procesarTransaccion(147, "Juan Perez", -1000);  // Retiro de 1000
        cajero.procesarTransaccion(2, "Maria Gomez", -500);  // Retiro de 500
        cajero.procesarTransaccion(3, "Carlos Rodriguez", -2000);  // Retiro de 2000

        
        System.out.println("-------------------------------------------------");
        cajero.mostrarEstado();

        
        System.out.println("-------------------------------------------------");
        // Eliminar cuentas de una fecha específica
        Date fechaEliminar = new Date();
        cajero.eliminarCuentasPorFecha(fechaEliminar);

        System.out.println("Estado del cajero automatico despues de eliminar cuentas de la fecha " + fechaEliminar + ":");
        cajero.mostrarEstado();
        
        
        
        
        System.out.println("---------------------------------------------------------------------------");
    CajeroAutomatico cajero1 = new CajeroAutomatico("Av. Principal 123", 1,
            "Banco Nacional", 10000, new Date());

    cajero1.procesarTransaccion(1, "paloma", -1000);  // Depósito de 1000
    cajero1.procesarTransaccion(2, "maria", -500);  // Retiro de 500
    cajero1.procesarTransaccion(3, "Carltos", -2000);  // Depósito de 2000
    cajero1.procesarTransaccion(4, "Bolano", -300);  // Retiro de 300

    cajero1.mostrarEstado();

    System.out.println("Retiros realizados por Clientes:");
    cajero1.mostrarRetiros("maria");
    }

}

