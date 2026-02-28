/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cajero;

import java.util.Scanner;

/**
 *
 * @author riosr
 */
public class Main {

    public static void main(String[] args) {
        // Ejecutar la GUI en el hilo de despacho de eventos de Swing
        javax.swing.SwingUtilities.invokeLater(() -> {
            CuentaBancaria modelo = new CuentaBancaria();
            CajeroController controlador = new CajeroController(modelo);
            PantallaGUI vista = new PantallaGUI(controlador);

            // Importante: El modelo registra a la GUI como observadora
            modelo.agregarObservador(vista);
        });
    }
}
