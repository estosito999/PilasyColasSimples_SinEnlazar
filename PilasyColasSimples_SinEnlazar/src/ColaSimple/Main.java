
package ColaSimple;

public class Main {
    public static void main(String[] args) {
        ColaSimple cola = new ColaSimple();
        ColaSimple cola1 = new ColaSimple();

        
        
        
        cola.leer(3);  // Solicita al usuario ingresar 3 números y los agrega a la cola

        cola.mostrarCola();  // Muestra la cola actual
       
        
        cola.adicionar(1);
        cola.adicionar(2);
        cola.adicionar(3);
        cola.adicionar(4);
        cola.adicionar(5);
        System.out.println(cola.numeroDeElementos());

        cola.mostrarCola();  // Salida: Cola: 1 2 3

        System.out.println("Primer dato o elemento de la cola: " + cola.verPrimerItem());  
        System.out.println("eliminar");
        cola.eliminar();
        cola.mostrarCola();  // Salida: Cola: 2 3
        System.out.println(cola.numeroDeElementos());
        System.out.println("la cola esta " + cola.estaLlena());
        System.out.println("la cola esta " + cola.estaVacia());
        System.out.println("Primer elemento de la cola: " + cola.verPrimerItem()); 
        
        System.out.println("Mover de la cola a la cola 1");
        cola1.vaciar(cola);
        cola1.mostrarCola();
        cola1.mostrar();
    }
}
