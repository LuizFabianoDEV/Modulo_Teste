package Exercicios;

/*
Crie um algoritimo usando DoWhile, Switch Case e IF que receba o nome de 3 candidatos e em seguida solicite
N votos a esses candidatos, só encerre o programa quando digitar 0 e em seguida, imprima o total de votos
que cada candidato recebeu e apresente quem venceu a eleição.
 */

import javax.swing.JOptionPane;
import java.util.Objects;
import java.util.Scanner;

public class UrnaEletronica {

    public static void main(String[] args) {


        String sair = "Saír";
        String condidato1, condidato2, condidato3;

        int somaVoto1 = 0;
        int somaVoto2 = 0;
        int somaVoto3 = 0;

        condidato1 = JOptionPane.showInputDialog(null, "Informe o Nome do 1º candidato:");

        condidato2 = JOptionPane.showInputDialog(null, "Informe o Nome do 2º candidato:");

        condidato3 = JOptionPane.showInputDialog(null, "Informe o Nome do 3º candidato:");


        Object[] voto = {sair, condidato1, condidato2, condidato3};

        int escolha;

        do {
            escolha = JOptionPane.showOptionDialog(null, "Escolha o Candidato", "VOTAÇÃO", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, voto, voto[0]);

            switch (escolha) {
                case 1:

                    somaVoto1++;
                    break;

                case 2:

                    somaVoto2++;
                    break;

                case 3:

                    somaVoto3++;
                    break;

                default:

                    break;
            }

        } while (escolha != 0);

        JOptionPane.showMessageDialog(null, "Votação Finalizada!");

        System.out.println("\n-------RESULTADO DA VOTAÇÃO------\n");
        System.out.println("Total de votos candidato " + condidato1 + " foi: " + somaVoto1);
        System.out.println("Total de votos candidato " + condidato2 + " foi: " + somaVoto2);
        System.out.println("Total de votos candidato " + condidato3 + " foi: " + somaVoto3);

        if (somaVoto1 > somaVoto2 && somaVoto1 > somaVoto3) {

            System.out.println("\nCandidato " + condidato1 + " venceu a votação com " + somaVoto1 + " votos");

        } else if (somaVoto2 > somaVoto1 && somaVoto2 > somaVoto3) {
            System.out.println("\nCandidato " + condidato2 + " venceu a votação com " + somaVoto2 + " votos");

        } else {
            System.out.println("\nCandidato " + condidato3 + " venceu a votação com " + somaVoto3 + " votos");
        }


    }

}

