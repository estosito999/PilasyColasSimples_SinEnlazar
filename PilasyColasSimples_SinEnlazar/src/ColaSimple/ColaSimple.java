package ColaSimple;

//Esta clase Cola simplee hereda de la clase Cola 
import java.util.Scanner;

/*Y lo unico que hacemos en esta clase es Poner 
sus metodos ya que en el otro estan los Atributos y su constructor*/
public class ColaSimple extends Cola {

    // Metodo esVacia estos metodos no se puede mostrar solamente llamando en el main
    public boolean estaVacia() {
        if (inicio > fin) {
            return true;
        } else {
            return false;
        }
    }

    // Metodo estaLlena estos metodos no se puede mostrar solamente llamando en el main
    public boolean estaLlena() {
        if (fin == MAX - 1) {
            return true;
        } else {
            return false;
        }
    }

    // Metodo numeroDeElementos
    public int numeroDeElementos() {
        return fin - inicio + 1;
    }

    // Metodo leer
    public void leer(int n) {
        Scanner leer = new Scanner(System.in);
        for (int i = 1; i <= n; i++) {
            System.out.print("Ingrese el numero " + i + ": ");
            int e = leer.nextInt();
            adicionar(e);
        }
    }

    public void adicionar(int item) {
        if (fin < MAX - 1) {
            fin++;
            V[fin] = item;
//Eeste else no es necesario ya que tengo un metodo la cual me dice si esta lleno o no
        }
        /**
         * else { System.out.println("La cola esta llena"); }
         */
    }

    public int eliminar() {
        if (!estaVacia()) {
            int item = V[inicio];
            inicio++;
            return item;
        } else {
            System.out.println("La cola está vacía");
            return -1; // Valor de error
        }
    }

    public int verPrimerItem() {
        if (!estaVacia()) {
            return V[inicio];
        } else {
            System.out.println("La cola está vacía");
            return -1; // Valor de error
        }
    }

    public void mostrarCola(){
        System.out.print("Cola: ");
        for (int i = inicio; i <= fin; i++) {
            System.out.print(V[i] + " ");
        }
        System.out.println();
    }
    
    public void mostrar() {
    ColaSimple aux = new ColaSimple();//Se crea una cola auxiliar aux.
    while (!estaVacia()) {
        int e = eliminar();
        System.out.print(e + " ");
        aux.adicionar(e);
//Se recorre la cola original, se muestran los elementos y se transfieren a la cola auxiliar.
    }
    System.out.println();
    //Se imprime una nueva línea.

    // Vuelve a agregar los elementos a la cola original en el orden correcto
    while (!aux.estaVacia()) {
        /*Se recorre la cola auxiliar, se vuelven a 
agregar los elementos a la cola original en el orden correcto.*/
        adicionar(aux.eliminar());
    }
}

    public void vaciar(ColaSimple aux) {
        while (!aux.estaVacia()) {
            adicionar(aux.eliminar());
        }
    }
}
