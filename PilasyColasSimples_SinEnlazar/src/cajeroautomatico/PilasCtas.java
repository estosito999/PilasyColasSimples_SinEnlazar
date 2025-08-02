
package cajeroautomatico;


public class PilasCtas extends EstructuraLinealCtas{
        private int tope;

        public PilasCtas() {
            tope = -1;
        }

        public boolean estaVacia() {
            return tope == -1;
        }

        public boolean estaLlena() {
            return tope == MAX - 1;
        }

        public void push(CuentaBancaria cuenta) {
            if (!estaLlena()) {
                tope++;
                V[tope] = cuenta;
            } else {
                System.out.println("La pila está llena");
            }
        }

        public CuentaBancaria pop() {
            if (!estaVacia()) {
                CuentaBancaria cuenta = V[tope];
                tope--;
                return cuenta;
            } else {
                System.out.println("La pila está vacia");
                return null;
            }
        }

        public CuentaBancaria peek() {
            if (!estaVacia()) {
                return V[tope];
            } else {
                System.out.println("La pila está vacia");
                return null;
            }
        }
    }
