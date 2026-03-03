import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        List<Personaje> lstPersonajes = new ArrayList<>();
        int op;

        do {
            System.out.println("---------MENÚ DE OPCIONES---------");
            System.out.println("1. Estado inicial");
            System.out.println("2. Crear Personajes");
            System.out.println("3. Buscar");
            System.out.println("4. Ganar experiencia");
            System.out.println("5. Subir de nivel");
            System.out.println("6. Hacer daño");
            System.out.println("7. Curarlo");
            System.out.println("8. Mostrar estado final");
            System.out.println("9. Salir");

            op = teclado.nextInt();

            switch (op) {
                case 1 -> {
                    System.out.println("--- ESTADO INICIAL ---");
                    for (Personaje p : lstPersonajes) p.mostrarEstado();
                }
                case 2 -> {
                    System.out.print("Ingrese el nombre del personaje: ");
                    String nombre = teclado.next();
                    lstPersonajes.add(new Personaje(nombre));
                    System.out.println("Personaje creado.");
                }
                case 3 -> {
                    Personaje encontrado = buscarPersonaje(lstPersonajes, teclado);
                    if (encontrado != null) encontrado.mostrarEstado();
                }
                case 4 -> {
                    Personaje p = buscarPersonaje(lstPersonajes, teclado);
                    if (p != null) {
                        System.out.print("Puntos de experiencia a sumar: ");
                        p.ganarExperiencia(teclado.nextInt());
                    }
                }
                case 5 -> {
                    Personaje p = buscarPersonaje(lstPersonajes, teclado);
                    if (p != null) p.subirNivel();
                }
                case 6 -> {
                    Personaje p = buscarPersonaje(lstPersonajes, teclado);
                    if (p != null) {
                        System.out.print("Recibiste daño: ");
                        p.recibirDaño(teclado.nextInt());
                    }
                }
                case 7 -> {
                    Personaje p = buscarPersonaje(lstPersonajes, teclado);
                    if (p != null) {
                        System.out.print("Puntos de curación: ");
                        p.curarse(teclado.nextInt());
                    }
                }
                case 8 -> {
                    System.out.println("--- ESTADO FINAL ---");
                    for (Personaje p : lstPersonajes) p.mostrarEstado();
                }
                case 9 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida.");
            }
        } while (op != 9);

        teclado.close();
    }public static Personaje buscarPersonaje(List<Personaje> lista, Scanner teclado) {
        if (lista.isEmpty()) {
            System.out.println("No hay personajes creados.");
            return null;
        }
        System.out.print("Ingrese el nombre del personaje: ");
        String nombre = teclado.next();
        for (Personaje p : lista) {
            if (p.getNombre().equalsIgnoreCase(nombre)) return p;
        }
        System.out.println("Personaje no encontrado.");
        return null;
    }
}