/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ejemplojdbc;

import controlador.ControladorCancha;
import modelo.CanchaDAO;
import vista.VistaCancha;

public class Ejemplojdbc {

    public static void main(String[] args) {

        VistaCancha vista         = new VistaCancha();
        CanchaDAO dao             = new CanchaDAO();
        ControladorCancha control = new ControladorCancha(vista, dao);

        boolean continuar = true;

        while (continuar) {
            int opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1 -> control.registrarNuevaCancha();
                case 2 -> control.consultarTodasLasCanchas();
                case 3 -> control.actualizarCancha();
                case 4 -> control.eliminarCancha();
                case 5 -> {
                    vista.mostrarMensaje("¡Hasta luego!");
                    continuar = false;
                }
                default -> vista.mostrarMensaje("Opción no válida. Intente de nuevo.");
            }
        }
    }
}
