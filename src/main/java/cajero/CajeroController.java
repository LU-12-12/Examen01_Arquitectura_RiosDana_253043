/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cajero;

/**
 *
 * @author riosr
 */
public class CajeroController {

    private CuentaBancaria modelo;

    public CajeroController(CuentaBancaria modelo) {
        this.modelo = modelo;
    }

    public void seleccionarMonto(double monto) {
        modelo.prepararPrevisualizacion(monto);
    }

    public void confirmarRetiro(double monto) {
        modelo.procesarRetiro(monto);
    }
}
