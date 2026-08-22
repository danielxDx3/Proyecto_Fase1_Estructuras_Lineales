package src;

public class LigaPro {

    private String[] equipos = {
            "BSC",
            "AUC",
            "ESP"
    };

    private int[][] partidosJugados = new int[3][3];

    // Constructor
    public LigaPro() {

        // Barcelona vs Aucas
        partidosJugados[0][1] = 1;
        partidosJugados[1][0] = 1;

        // Barcelona vs Espoli
        partidosJugados[0][2] = 1;
        partidosJugados[2][0] = 1;

        // Aucas vs Espoli
        partidosJugados[1][2] = 1;
        partidosJugados[2][1] = 1;
    }

    public static void main() {
    }

    // Mostrar todos los equipos
    public void mostrarEquipos() {

        IO.println();
        IO.println("EQUIPOS DE LIGAPRO");
        IO.println("-".repeat(30));

        for (String equipo : equipos) {
            IO.println(equipo);
        }
    }

    // Buscar equipo
    public void buscarEquipo(String nombre) {

        int posicion = Buscador.buscarEquipo(equipos, nombre);

        if (posicion != -1) {

            IO.println();
            IO.println("Equipo encontrado: " + equipos[posicion]);
            IO.println("Posición: " + posicion);

            IO.println("Partidos registrados:");

            for (int j = 0; j < equipos.length; j++) {

                if (partidosJugados[posicion][j] == 1) {

                    IO.println(
                            "- " + equipos[posicion]
                                    + " vs "
                                    + equipos[j]
                    );
                }
            }

        } else {

            IO.println();
            IO.println("Equipo no encontrado.");
        }
    }

    // Mostrar matriz
    public void mostrarPartidos() {

        IO.println();
        IO.println("MATRIZ DE PARTIDOS");
        IO.println("-".repeat(30));

        for (int i = 0; i < equipos.length; i++) {

            IO.print(equipos[i] + " ");

            for (int j = 0; j < equipos.length; j++) {

                IO.print(partidosJugados[i][j] + " ");
            }

            IO.println();
        }
    }
}