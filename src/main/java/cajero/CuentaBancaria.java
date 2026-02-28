/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cajero;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author riosr
 */
public class CuentaBancaria extends Subject {

    
    private String titular = "Sofia Alcaraz";
    private String numeroCuenta = "9876543210123456";
    private double saldoDisponible = 3500.00;
    private final double COMISION_FIJA = 12.50;

    public void prepararPrevisualizacion(double monto) {
        double saldoProyectado = saldoDisponible - (monto + COMISION_FIJA);
        notificarCambio(titular, saldoDisponible, COMISION_FIJA, saldoProyectado);
    }

    public void procesarRetiro(double monto) {
        double total = monto + COMISION_FIJA;
        if (saldoDisponible >= total) {
            saldoDisponible -= total;
            String enmascarada = "****" + numeroCuenta.substring(numeroCuenta.length() - 4);
            notificarExito(enmascarada, titular, monto, COMISION_FIJA);
        } else {
            notificarError("Saldo insuficiente. Fondos: $" + saldoDisponible);
        }
    }
}
