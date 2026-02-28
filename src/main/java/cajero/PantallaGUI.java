/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cajero;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *
 * @author riosr
 */
public class PantallaGUI extends JFrame implements Observer {

    private CajeroController controlador;
    private JTextArea areaInfoDerecha;
    private double montoSeleccionado = 0;

    public PantallaGUI(CajeroController controlador) {
        this.controlador = controlador;
        configurarVentana();
    }

    private void configurarVentana() {
        setTitle("ATM Simulator");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 2));

        // Panel Izquierdo: Botones de Retiro
        JPanel panelIzquierdo = new JPanel(new GridLayout(5, 1, 10, 10));
        panelIzquierdo.setBorder(BorderFactory.createTitledBorder("Seleccione Monto"));

        double[] montos = {200, 400, 600, 800};
        for (double m : montos) {
            JButton btn = new JButton("$" + m);
            btn.addActionListener(e -> {
                this.montoSeleccionado = m;
                controlador.seleccionarMonto(m);
            });
            panelIzquierdo.add(btn);
        }

        JButton btnRetirar = new JButton("RETIRAR EFECTIVO");
        btnRetirar.setBackground(Color.GREEN);
        btnRetirar.addActionListener(e -> controlador.confirmarRetiro(montoSeleccionado));
        panelIzquierdo.add(btnRetirar);

        // Panel Derecho: Estado de Cuenta y Recibo
        areaInfoDerecha = new JTextArea();
        areaInfoDerecha.setEditable(false);
        areaInfoDerecha.setBackground(Color.BLACK);
        areaInfoDerecha.setForeground(Color.CYAN);
        areaInfoDerecha.setFont(new Font("Monospaced", Font.BOLD, 12));
        JScrollPane scroll = new JScrollPane(areaInfoDerecha);
        scroll.setBorder(BorderFactory.createTitledBorder("Estado / Recibo"));

        add(panelIzquierdo);
        add(scroll);
        setVisible(true);
    }

    @Override
    public void actualizarPrevisualizacion(String n, double sa, double c, double sf) {
        areaInfoDerecha.setText("--- ESTADO PROYECTADO ---\n\n");
        areaInfoDerecha.append("Cliente: " + n + "\n");
        areaInfoDerecha.append("Saldo Actual: $" + sa + "\n");
        areaInfoDerecha.append("Comisión: $" + c + "\n");
        areaInfoDerecha.append("Saldo Final: $" + sf + "\n");
        areaInfoDerecha.append("\n-------------------------");
    }

    @Override
    public void generarRecibo(String c, String n, double m, double com) {
        areaInfoDerecha.setText("--- RECIBO DE RETIRO ---\n\n");
        areaInfoDerecha.append("CUENTA: " + c + "\n");
        areaInfoDerecha.append("TITULAR: " + n + "\n");
        areaInfoDerecha.append("MONTO: $" + m + "\n");
        areaInfoDerecha.append("COMISIÓN: $" + com + "\n\n");
        areaInfoDerecha.append("STATUS: ÉXITO");
        JOptionPane.showMessageDialog(this, "Retiro exitoso. Tome su dinero.");
    }

    @Override
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error de Saldo", JOptionPane.ERROR_MESSAGE);
    }
}
