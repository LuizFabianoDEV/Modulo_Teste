package Exercicios;

import java.util.Scanner;

public class Tabuada {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero = 0;
        int resultado = 0;

        System.out.println("Digite o Número da Tabuada: ");

        try {
            numero = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Por favor, digite um número inteiro.");
            sc.close();
            return;
        }
        System.out.println("Tabuada do " + numero + "\n");

        for (int contador = 1; contador <= 10; contador++) {

            resultado = numero * contador;

            System.out.println(numero + " x " + contador + " = " + resultado);
        }
        sc.close();
    }

}
