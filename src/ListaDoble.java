package src;

/**
 * Lista doblemente enlazada.
 * Cada nodo mantiene enlaces al nodo anterior y al siguiente.
 */
public class ListaDoble {

    private static class Nodo {
        String dato;
        Nodo anterior;
        Nodo siguiente;

        Nodo(String dato) {
            this.dato = dato;
        }
    }

    private Nodo cabeza;
    private Nodo cola;
    private int tamaño;

    public void insertarFinal(String dato) {
        if (dato == null) {
            return;
        }

        Nodo nuevo = new Nodo(dato);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.anterior = cola;
            cola.siguiente = nuevo;
            cola = nuevo;
        }

        tamaño++;
    }

    public void insertarInicio(String dato) {
        if (dato == null) {
            return;
        }

        Nodo nuevo = new Nodo(dato);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }

        tamaño++;
    }

    public boolean eliminar(String dato) {
        Nodo actual = cabeza;

        while (actual != null) {
            if (actual.dato.equals(dato)) {

                if (actual.anterior != null) {
                    actual.anterior.siguiente = actual.siguiente;
                } else {
                    cabeza = actual.siguiente;
                }

                if (actual.siguiente != null) {
                    actual.siguiente.anterior = actual.anterior;
                } else {
                    cola = actual.anterior;
                }

                tamaño--;
                return true;
            }

            actual = actual.siguiente;
        }

        return false;
    }

    public void mostrarAdelante() {
        Nodo actual = cabeza;

        IO.print("NULL <-> ");

        while (actual != null) {
            IO.print(actual.dato + " <-> ");
            actual = actual.siguiente;
        }

        IO.println("NULL");
    }

    public void mostrarAtras() {
        Nodo actual = cola;

        IO.print("NULL <-> ");

        while (actual != null) {
            IO.print(actual.dato + " <-> ");
            actual = actual.anterior;
        }

        IO.println("NULL");
    }

    public int tamaño() {
        return tamaño;
    }

    public static void demo() {
        IO.println("LISTA DOBLEMENTE ENLAZADA");
        IO.println("-".repeat(30));

        ListaDoble lista = new ListaDoble();

        lista.insertarFinal("Eduardo");
        lista.insertarFinal("Carlos");
        lista.insertarFinal("Diana");

        IO.println("Recorrido hacia adelante:");
        lista.mostrarAdelante();

        IO.println("Recorrido hacia atrás:");
        lista.mostrarAtras();

        lista.eliminar("Carlos");

        IO.println("Después de borrar Carlos:");
        lista.mostrarAdelante();
    }
}
