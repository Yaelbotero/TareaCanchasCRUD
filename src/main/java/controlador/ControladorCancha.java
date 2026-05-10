/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Cancha;
import modelo.CanchaDAO;
import vista.VistaCancha;
import java.util.List;

public class ControladorCancha {
    private VistaCancha vista;
    private CanchaDAO modeloDAO;

    public ControladorCancha(VistaCancha vista, CanchaDAO modeloDAO) {
        this.vista = vista;
        this.modeloDAO = modeloDAO;
    }

    // ── CREATE ──────────────────────────────────────────────────
    public void registrarNuevaCancha() {
        vista.mostrarMensaje("--- REGISTRO DE NUEVA CANCHA ---");

        String nombre   = vista.pedirNombre();
        String deporte  = vista.pedirDeporte();
        int capacidad   = vista.pedirCapacidad();

        Cancha nuevaCancha = new Cancha(nombre, deporte, capacidad);
        boolean exito = modeloDAO.guardarCancha(nuevaCancha);

        if (exito) {
            vista.mostrarMensaje("¡Cancha registrada exitosamente!");
        } else {
            vista.mostrarMensaje("Error al registrar la cancha.");
        }
    }

    // ── READ ────────────────────────────────────────────────────
    public void consultarTodasLasCanchas() {
        List<Cancha> canchas = modeloDAO.obtenerTodas();
        vista.mostrarListaCanchas(canchas);
    }

    // ── UPDATE ──────────────────────────────────────────────────
    public void actualizarCancha() {
        vista.mostrarMensaje("--- ACTUALIZAR CANCHA ---");

        // Mostrar lista para que el usuario vea los IDs disponibles
        consultarTodasLasCanchas();

        int id = vista.pedirId();
        Cancha cancha = modeloDAO.obtenerPorId(id);

        if (cancha == null) {
            vista.mostrarMensaje("No existe una cancha con ese ID.");
            return;
        }

        vista.mostrarMensaje("Cancha actual: " + cancha);
        vista.mostrarMensaje("Ingrese los nuevos datos:");

        String nombre   = vista.pedirNombre();
        String deporte  = vista.pedirDeporte();
        int capacidad   = vista.pedirCapacidad();

        cancha.setNombre(nombre);
        cancha.setDeporte(deporte);
        cancha.setCapacidad(capacidad);

        boolean exito = modeloDAO.actualizarCancha(cancha);

        if (exito) {
            vista.mostrarMensaje("¡Cancha actualizada exitosamente!");
        } else {
            vista.mostrarMensaje("Error al actualizar la cancha.");
        }
    }

    // ── DELETE ──────────────────────────────────────────────────
    public void eliminarCancha() {
        vista.mostrarMensaje("--- ELIMINAR CANCHA ---");

        // Mostrar lista para que el usuario vea los IDs disponibles
        consultarTodasLasCanchas();

        int id = vista.pedirId();
        boolean exito = modeloDAO.eliminarCancha(id);

        if (exito) {
            vista.mostrarMensaje("¡Cancha eliminada exitosamente!");
        } else {
            vista.mostrarMensaje("No se encontró ninguna cancha con ese ID.");
        }
    }
}