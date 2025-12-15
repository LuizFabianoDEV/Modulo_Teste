package Exercicios;

import javax.swing.JOptionPane;
import java.util.Scanner;

public class VerificarParImpar {

    public static void main(String[] args) {

       /* int num1 = 0;


        Scanner sc = new Scanner(System.in);


        System.out.println("Digite um Número Inteiro Número: ");
        num1 = sc.nextInt();

        if (num1 % 2 == 0) {

            System.out.println("O Número: " + num1 + " é Par!");

        } else {

            System.out.println("O Número: " + num1 + " é Impar!");

        }
        sc.close();*/

        /*int num = 0;

        try {

            num = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite um Número Inteiro", "⚠️Leia com Atenção!!!", JOptionPane.QUESTION_MESSAGE));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Entrada Inválida, Certifique-se de Digitar um Número Inteiro", "ERRO", JOptionPane.ERROR_MESSAGE);
            return;

        }

        if (num % 2 == 0) {
            JOptionPane.showMessageDialog(null, "o Número: " + num + " é PAR");

        } else {
            JOptionPane.showMessageDialog(null, "o Número: " + num + " é IMPAR");
*/

        Object[] opcoes = {"Pizza", "Salada", "Esfiha"};

        int escolha = JOptionPane.showOptionDialog(null, "O que você gostaria de almoçar?","Menu", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,null,opcoes, opcoes[0]);

        switch (escolha) {
            case 0:
                JOptionPane.showMessageDialog(null, "Você escolheu Pizza. Ótima pedida!");
                break;
            case 1:
                JOptionPane.showMessageDialog(null, "Você escolheu Salada. Opção saudável!");
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "Você escolheu Esfiha. Bom apetite!");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Nenhuma opção foi selecionada.");
                break;
        }


        }



    }
