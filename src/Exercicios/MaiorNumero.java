package Exercicios;

import java.nio.channels.ScatteringByteChannel;
import java.util.Scanner;

public class MaiorNumero {

    public static void main(String[] args) {

        int num1 = 0;
        int num2 = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o Primeiro Número: ");

        try {
            num1 = sc.nextInt();

            System.out.println("Digite o Segundo Número: ");
            num2 = sc.nextInt();

        } catch (Exception e) {
            System.out.println("⚠️ERRO:DIGITE UMA VALOR VÁLIDO...!!!");
        }
        if (num1 > num2){
            System.out.println(num1 + " É maior que "+num2);
        }else{
            System.out.println(num2 + " É maior que "+num1);
        }
        sc.close();
    }

       /* Scanner sc = new Scanner(System.in);

        int opcao = 0;

        System.out.println("     Menu");
        System.out.println("1. Novo Jogo");
        System.out.println("2. Carregar Jogo");
        System.out.println("3. Configuração");
        System.out.println("4. Sair\n");
        System.out.println("Escolha uma Opção");

        while (opcao != 4) {
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("1 Novo Jogo Iniciado");
                    break;
                case 2:
                    System.out.println("2 Carregando Jogo");
                    break;
                case 3:
                    System.out.println("3 Configurações Abertas");
                    break;
                case 4:
                    System.out.println("4 Saindo do Jogo ate Mais Ver");
                    break;
                default:
                    System.out.println("Opção Inválida. Tente Novamente.");


            }

        }
        sc.close();*/
}
