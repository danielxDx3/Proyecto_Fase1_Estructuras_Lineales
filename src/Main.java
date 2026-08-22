package src;

public class Main {

    public static void main(String[] args) {

        RedSocial redSocial = new RedSocial();
        redSocial.cargarDatos();

        LigaPro ligaPro = new LigaPro();

        int opcion;

        do {

            IO.println();
            IO.println("================================");
            IO.println("       SISTEMA PRINCIPAL");
            IO.println("================================");
            IO.println("1. Buscar persona");
            IO.println("2. Mostrar todas las personas");
            IO.println("3. Buscar equipo de LigaPro");
            IO.println("4. Mostrar todos los equipos");
            IO.println("5. Mostrar red de amigos");
            IO.println("6. Mostrar partidos de LigaPro");
            IO.println("7. Salir");
            IO.println("================================");

            String entrada = IO.readln("Seleccione una opción: ");

            try {

                opcion = Integer.parseInt(entrada);

            } catch (NumberFormatException e) {

                IO.println("Ingrese un número válido.");
                opcion = 0;
            }

            switch (opcion) {

                case 1:

                    String persona =
                            IO.readln("Ingrese el nombre de la persona: ");

                    redSocial.buscarUsuario(persona);

                    break;

                case 2:

                    IO.println();
                    IO.println("PERSONAS REGISTRADAS");
                    IO.println("-".repeat(30));

                    IO.println("Eduardo");
                    IO.println("Carlos");
                    IO.println("Diana");

                    break;

                case 3:

                    String equipo =
                            IO.readln("Ingrese el equipo (BSC, AUC o ESP): ");

                    ligaPro.buscarEquipo(equipo);

                    break;

                case 4:

                    ligaPro.mostrarEquipos();

                    break;

                case 5:

                    redSocial.mostrarRed();

                    break;

                case 6:

                    ligaPro.mostrarPartidos();

                    break;

                case 7:

                    IO.println();
                    IO.println("Programa finalizado.");

                    break;

                default:

                    IO.println();
                    IO.println("Opción no válida.");
            }

        } while (opcion != 7);
    }
}