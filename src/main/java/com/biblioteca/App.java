package com.biblioteca;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BibliotecaUI ui = new BibliotecaUI();
            ui.setVisible(true);
        });
    }
}
