/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.util.List;
import java.util.Scanner;
import modelo.Cancha;

public class VistaCancha {
    private Scanner scanner;

    public VistaCancha() {
        scanner = new Scanner(System.in);
    }

    // ── Menú principal ──────────────────────────────────────────
    public int mostrarMenu() {
        System.out.println("\n=============================");
        System.out.println("   GESTIÓN DE CANCHAS");
        System.out.println("=============================");
        System.out.println("1. Registrar nueva cancha");
        System.out.println("2. Consultar todas las canchas");
        System.out.println("3. Actualizar una cancha");
        System.out.println("4. Eliminar una cancha");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    // ── Entradas ────────────────────────────────────────────────
    public String pedirNombre() {
        System.out.print("Ingrese el nombre de la cancha: ");
        return scanner.nextLine();
    }

    public String pedirDeporte() {
        System.out.print("Ingrese el deporte (ej. Fútbol, Tenis): ");
        return scanner.nextLine();
    }

    public int pedirCapacidad() {
        System.out.print("Ingrese la capacidad (número de jugadores): ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    public int pedirId() {
        System.out.print("Ingrese el ID de la cancha: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    // ── Salidas ─────────────────────────────────────────────────
    public void mostrarMensaje(String mensaje) {
        System.out.println(">>> " + mensaje);
    }

    public void mostrarListaCanchas(List<Cancha> canchas) {
        if (canchas.isEmpty()) {
            System.out.println(">>> No hay canchas registradas.");
            return;
        }
        System.out.println("\n--- LISTA DE CANCHAS ---");
        for (Cancha c : canchas) {
            System.out.println(c); // usa el toString() de Cancha
        }
        System.out.println("------------------------");
    }

    public void mostrarCancha(Cancha cancha) {
        if (cancha == null) {
            System.out.println(">>> Cancha no encontrada.");
        } else {
            System.out.println(">>> Cancha encontrada: " + cancha);
        }
    }
}