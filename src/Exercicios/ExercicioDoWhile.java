package Exercicios;

import javax.swing.JOptionPane;

public class ExercicioDoWhile {

    public static void main(String[] args) {

        double numero;

        do {
            numero = Double.parseDouble(JOptionPane.showInputDialog("Digite um numero entre 1 e 5 para encerrar o programa"));

            if (numero < 1 || numero > 5) {
                JOptionPane.showMessageDialog(null, "Número incorreto, tente novamente", "⚠️ERRO", JOptionPane.ERROR_MESSAGE);
            }

        } while (numero < 1 || numero > 5);
        JOptionPane.showMessageDialog(null, "Muito bem, algoritimo encerrado", "Finalizado...!!!", JOptionPane.INFORMATION_MESSAGE);

    }
}
