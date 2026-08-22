package src;

public class Buscador {

    // Buscar una persona dentro de una lista
    public static int buscarPersona(String[] personas, String buscado) {

        long inicio = System.nanoTime();

        int posicion = -1;

        for (int i = 0; i < personas.length; i++) {

            if (personas[i].equalsIgnoreCase(buscado)) {
                posicion = i;
                break;
            }
        }

        long fin = System.nanoTime();

        IO.println("Tiempo de búsqueda: " + (fin - inicio) + " nanosegundos");

        return posicion;
    }

    // Buscar un equipo de LigaPro
    public static int buscarEquipo(String[] equipos, String buscado) {

        long inicio = System.nanoTime();

        int posicion = -1;

        for (int i = 0; i < equipos.length; i++) {

            if (equipos[i].equalsIgnoreCase(buscado)) {
                posicion = i;
                break;
            }
        }

        long fin = System.nanoTime();

        IO.println("Tiempo de búsqueda: " + (fin - inicio) + " nanosegundos");

        return posicion;
    }
}