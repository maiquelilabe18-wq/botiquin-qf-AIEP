package org.example;

import org.example.vista.VentanaPrincipal;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada de la aplicación Botiquín.
 */
public class Main {
    public static void main(String[] args) {
        // Swing debe crearse y manipularse en el Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
