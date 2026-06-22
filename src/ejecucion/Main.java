package ejecucion;

import estructuras.Evaluador;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {

    // Constructor
    public Main() {
        Evaluador evaluador = new Evaluador();

        setTitle("Calculadora");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 10, 10));

        JTextField cajaExpresion = new JTextField(15);
        JButton botonCalcular = new JButton("Procesar y Calcular");
        JLabel etiquetaPostfija = new JLabel("Notación Postfija: ", SwingConstants.CENTER);
        JLabel etiquetaResultado = new JLabel("Resultado Final: ", SwingConstants.CENTER);

        botonCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String texto = cajaExpresion.getText().trim();

                if (texto.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor, digite una fórmula.");
                    return;
                }

                try {
                    String postfija = evaluador.convertir(texto);
                    etiquetaPostfija.setText("Notación Postfija: " + postfija);

                    double resultado = evaluador.evaluar(postfija);
                    etiquetaResultado.setText("Resultado Final: " + resultado);
                } catch (Exception error) {
                    JOptionPane.showMessageDialog(null, "Error: " + error.getMessage());
                }
            }
        });

        add(new JLabel("Expresión Infija (ej: (20*30)+6):", SwingConstants.CENTER));
        add(cajaExpresion);
        add(botonCalcular);
        add(etiquetaPostfija);
        add(etiquetaResultado);
    }

    public static void main(String[] args) {
        new Main().setVisible(true);
    }
}