package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class RedSocial {

    private Map<String, List<String>> redAmigos = new HashMap<>();

    public static void demo() {
    }

    // Registrar usuario
    private void registrarUsuario(String usuario) {

        redAmigos.putIfAbsent(usuario, new ArrayList<>());
    }

    // Conectar dos amigos
    public void conectarAmigos(String usuario1, String usuario2) {

        registrarUsuario(usuario1);
        registrarUsuario(usuario2);

        if (!redAmigos.get(usuario1).contains(usuario2)) {
            redAmigos.get(usuario1).add(usuario2);
        }

        if (!redAmigos.get(usuario2).contains(usuario1)) {
            redAmigos.get(usuario2).add(usuario1);
        }
    }

    // Mostrar toda la red
    public void mostrarRed() {

        IO.println();
        IO.println("RED DE AMIGOS");
        IO.println("-".repeat(30));

        for (String usuario : redAmigos.keySet()) {

            IO.println(
                    usuario + " es amigo de: "
                            + redAmigos.get(usuario)
            );
        }
    }

    // Buscar una persona
    public void buscarUsuario(String usuario) {

        String[] personas = redAmigos.keySet().toArray(new String[0]);

        int posicion = Buscador.buscarPersona(personas, usuario);

        if (posicion != -1) {

            String encontrado = personas[posicion];

            IO.println();
            IO.println("Usuario encontrado: " + encontrado);
            IO.println("Amigos: " + redAmigos.get(encontrado));

        } else {

            IO.println();
            IO.println("Usuario no encontrado.");
        }
    }

    // Crear la red inicial
    public void cargarDatos() {

        conectarAmigos("Eduardo", "Carlos");
        conectarAmigos("Eduardo", "Diana");
        conectarAmigos("Carlos", "Diana");
    }
}