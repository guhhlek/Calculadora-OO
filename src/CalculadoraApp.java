package src;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionListener;

public class CalculadoraApp {

    private Calculadora calc = new Calculadora();
    private JTextField num1, num2, resultado;

    public CalculadoraApp() {
        JFrame frame = new JFrame("Calculadora Clean");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 300);
        frame.setLayout(new GridBagLayout());
        frame.getContentPane().setBackground(new Color(245, 245, 245)); // fundo neutro

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        Font fonteTexto = new Font("Segoe UI", Font.PLAIN, 16);

        // Campos de entrada
        num1 = new JTextField(10);
        num2 = new JTextField(10);
        resultado = new JTextField(10);
        resultado.setEditable(false);
        resultado.setBackground(new Color(230, 230, 250)); // fundo leve para resultado
        resultado.setFont(fonteTexto);

        num1.setFont(fonteTexto);
        num2.setFont(fonteTexto);

        // Labels
        c.gridx = 0;
        c.gridy = 0;
        frame.add(new JLabel("Número 1:"), c);
        c.gridx = 1;
        frame.add(num1, c);

        c.gridx = 0;
        c.gridy = 1;
        frame.add(new JLabel("Número 2:"), c);
        c.gridx = 1;
        frame.add(num2, c);

        c.gridx = 0;
        c.gridy = 2;
        frame.add(new JLabel("Resultado:"), c);
        c.gridx = 1;
        frame.add(resultado, c);

        // Botões com cores suaves e uniformes
        JButton somarBtn = criarBotao(" + ", new Color(100, 149, 237), e -> calcular("+"));
        JButton subtrairBtn = criarBotao(" - ", new Color(100, 149, 237), e -> calcular("-"));
        JButton multiplicarBtn = criarBotao(" × ", new Color(100, 149, 237), e -> calcular("*"));
        JButton dividirBtn = criarBotao(" ÷ ", new Color(100, 149, 237), e -> calcular("/"));

        c.gridx = 0;
        c.gridy = 3;
        frame.add(somarBtn, c);
        c.gridx = 1;
        frame.add(subtrairBtn, c);
        c.gridx = 0;
        c.gridy = 4;
        frame.add(multiplicarBtn, c);
        c.gridx = 1;
        frame.add(dividirBtn, c);

        frame.setLocationRelativeTo(null); // centraliza a janela
        frame.setVisible(true);
    }

    private JButton criarBotao(String texto, Color cor, ActionListener action) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 2));
        btn.addActionListener(action);

        // Efeito de hover sutil
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(cor.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(cor);
            }
        });

        return btn;
    }

    private void calcular(String operacao) {
        try {
            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            double res = 0;
            switch (operacao) {
                case "+":
                    res = calc.somar(a, b);
                    break;
                case "-":
                    res = calc.subtrair(a, b);
                    break;
                case "*":
                    res = calc.multiplicar(a, b);
                    break;
                case "/":
                    res = calc.dividir(a, b);
                    break;
            }
            resultado.setText(String.valueOf(res));
        } catch (NumberFormatException e) {
            resultado.setText("Número inválido!");
        } catch (ArithmeticException e) {
            resultado.setText("Erro: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CalculadoraApp::new);
    }
}