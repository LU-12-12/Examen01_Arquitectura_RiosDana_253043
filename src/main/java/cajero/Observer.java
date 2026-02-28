/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cajero;

/**
 *
 * @author riosr
 */
public interface Observer {

    void actualizarPrevisualizacion(String nombre, double saldoActual, double comision, double saldoFinal);

    void generarRecibo(String cuentaEnmascarada, String nombre, double monto, double comision);

    void mostrarError(String mensaje);
}
