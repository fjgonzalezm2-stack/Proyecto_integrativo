/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.*;
import javax.swing.*;

public class PantallaCarga {

    private JProgressBar barra;
    private JLabel lbltextoCarga;

    public void mostrarCarga() {

        JWindow winCarga = new JWindow();
        winCarga.setSize(500, 500);
        winCarga.setLocationRelativeTo(null);
        winCarga.setLayout(new BorderLayout());

        JPanel pnlCarga = new JPanel();
        pnlCarga.setLayout(null);
        pnlCarga.setBackground(Color.BLACK);

        lbltextoCarga = new JLabel("", SwingConstants.CENTER);
        lbltextoCarga.setForeground(Color.GREEN);
        lbltextoCarga.setBounds(50, 190, 400, 30);
        pnlCarga.add(lbltextoCarga);

        barra = new JProgressBar();
        barra.setBounds(50, 250, 400, 15);
        barra.setValue(0);
        barra.setStringPainted(true);
        barra.setForeground(Color.GREEN);
        pnlCarga.add(barra);

        winCarga.add(pnlCarga);
        winCarga.setVisible(true);

        new Thread(() -> {
            try {
                actualizarEstado("Cargando...");
                actualizarBarra(30);
                Thread.sleep(1000);

                actualizarEstado("...");
                actualizarBarra(70);
                Thread.sleep(1500);

                actualizarEstado("Iniciando...");
                actualizarBarra(100);
                Thread.sleep(800);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            SwingUtilities.invokeLater(() -> {
                winCarga.dispose();

                VentanaPrincipal ventana = new VentanaPrincipal();
                ventana.setVisible(true);
            });

        }).start();
    }

    private void actualizarBarra(int valor) {
        SwingUtilities.invokeLater(() -> {
            barra.setValue(valor);
        });
    }

    private void actualizarEstado(String mensaje) {
        SwingUtilities.invokeLater(() -> {
            lbltextoCarga.setText(mensaje);
        });
    }
}