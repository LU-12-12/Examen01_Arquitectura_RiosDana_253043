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
public abstract class Subject {

    private List<Observer> observadores = new ArrayList<>();

    public void agregarObservador(Observer o) {
        observadores.add(o);
    }

    protected void notificarCambio(String n, double sa, double c, double sf) {
        for (Observer o : observadores) {
            o.actualizarPrevisualizacion(n, sa, c, sf);
        }
    }

    protected void notificarExito(String ce, String n, double m, double c) {
        for (Observer o : observadores) {
            o.generarRecibo(ce, n, m, c);
        }
    }

    protected void notificarError(String msg) {
        for (Observer o : observadores) {
            o.mostrarError(msg);
        }
    }
}
