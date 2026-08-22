package src;

/**
 * Lista enlazada simple.
 * Cada nodo mantiene el dato y un enlace al siguiente nodo.
 */
public class ListaSimple {

    private static class Nodo {
        String dato;
        Nodo siguiente;

        Nodo(String dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    private Nodo cabeza;
    private int tamaño;

    public void insertarInicio(String dato) {
        if (dato == null) {
            return;
        }

        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tamaño++;
    }

    public void insertarFinal(String dato) {
        if (dato == null) {
            return;
        }

        Nodo nuevo = new Nodo(dato);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;

            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }

            actual.siguiente = nuevo;
        }

        tamaño++;
    }

    public boolean eliminar(String dato) {
        if (cabeza == null || dato == null) {
            return false;
        }

        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.siguiente;
            tamaño--;
            return true;
        }

        Nodo actual = cabeza;

        while (actual.siguiente != null) {
            if (actual.siguiente.dato.equals(dato)) {
                actual.siguiente = actual.siguiente.siguiente;
                tamaño--;
                return true;
            }

            actual = actual.siguiente;
        }

        return false;
    }

    public boolean contiene(String dato) {
        Nodo actual = cabeza;

        while (actual != null) {
            if (actual.dato.equals(dato)) {
                return true;
            }
            actual = actual.siguiente;
        }

        return false;
    }

    public int tamaño() {
        return tamaño;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void mostrar() {
        Nodo actual = cabeza;

        IO.print("NULL <- ");

        while (actual != null) {
            IO.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }

        IO.println("NULL");
    }

    public static void demo() {
        IO.println("LISTA ENLAZADA SIMPLE");
        IO.println("-".repeat(30));

        ListaSimple lista = new ListaSimple();

        lista.insertarFinal("Eduardo");
        lista.insertarFinal("Carlos");
        lista.insertarFinal("Diana");

        IO.println("Después de insertar:");
        lista.mostrar();

        lista.eliminar("Carlos");

        IO.println("Después de borrar Carlos:");
        lista.mostrar();

        IO.println("¿Está Eduardo? " + lista.contiene("Eduardo"));
        IO.println("Tamaño: " + lista.tamaño());
    }
}
