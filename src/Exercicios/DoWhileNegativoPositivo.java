package Exercicios;

import javax.swing.*;
import java.util.Scanner;

public class DoWhileNegativoPositivo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int contador;

        do {

            System.out.println("Digite um numero: ");
            contador = sc.nextInt();

            if (contador < 0) {
                System.out.println(contador + " é negativo\n");
            } else if (contador > 0) {
                System.out.println(contador + " é positivo\n");
            }

        } while (contador != 0);
        System.out.println("Número zero selecionado, algoritimo finalizado\n");
    }
}
