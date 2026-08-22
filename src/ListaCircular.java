package src;

/**
 * Lista circular simple.
 * El último nodo apunta nuevamente al primero.
 */
public class ListaCircular {

    private static class Nodo {
        String dato;
        Nodo siguiente;

        Nodo(String dato) {
            this.dato = dato;
        }
    }

    private Nodo ultimo;
    private int tamaño;

    public void insertarFinal(String dato) {
        if (dato == null) {
            return;
        }

        Nodo nuevo = new Nodo(dato);

        if (ultimo == null) {
            ultimo = nuevo;
            nuevo.siguiente = nuevo;
        } else {
            nuevo.siguiente = ultimo.siguiente;
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }

        tamaño++;
    }

    public boolean eliminar(String dato) {
        if (ultimo == null || dato == null) {
            return false;
        }

        Nodo anterior = ultimo;
        Nodo actual = ultimo.siguiente;

        do {
            if (actual.dato.equals(dato)) {

                if (actual == ultimo && actual.siguiente == ultimo) {
                    ultimo = null;
                } else {
                    anterior.siguiente = actual.siguiente;

                    if (actual == ultimo) {
                        ultimo = anterior;
                    }
                }

                tamaño--;
                return true;
            }

            anterior = actual;
            actual = actual.siguiente;

        } while (actual != ultimo.siguiente);

        return false;
    }

    public void mostrar() {
        if (ultimo == null) {
            IO.println("Lista vacía");
            return;
        }

        Nodo primero = ultimo.siguiente;
        Nodo actual = primero;

        do {
            IO.print(actual.dato + " -> ");
            actual = actual.siguiente;
        } while (actual != primero);

        IO.println("(vuelve al inicio)");
    }

    public int tamaño() {
        return tamaño;
    }

    public static void demo() {
        IO.println("LISTA CIRCULAR");
        IO.println("-".repeat(30));

        ListaCircular lista = new ListaCircular();

        lista.insertarFinal("Eduardo");
        lista.insertarFinal("Carlos");
        lista.insertarFinal("Diana");

        IO.println("Lista circular:");
        lista.mostrar();

        lista.eliminar("Carlos");

        IO.println("Después de borrar Carlos:");
        lista.mostrar();
    }
}
