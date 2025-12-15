package Exercicios;

import java.util.Locale;
import java.util.Scanner;

public class CalculoMedia {

    public static void main(String[] args) {

       Locale.setDefault(Locale.US);

        double nota1 = 0;
        double nota2 = 0;
        double nota3 = 0;
        double media = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a Primeira Nota: ");
        try {

        nota1 = sc.nextDouble();

        System.out.println("Digite a Segunda Nota: ");
        nota2 = sc.nextDouble();

        System.out.println("Digite a Terceira Nota: ");
        nota3 = sc.nextDouble();

        media = (nota1 + nota2 + nota3) / 3;


    } catch (Exception e) {
            System.out.println("⚠️ERRO: VALOR INCORRETO, DIGITE APENAS NÚMERO..!!");
        }

        System.out.printf("Média do Aluno é: %.1f", media );

        sc.close();
    }
}
