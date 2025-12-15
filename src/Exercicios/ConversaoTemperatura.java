package Exercicios;

import java.util.Scanner;

public class ConversaoTemperatura {

   public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

       double celsius = 0;
       double fah = 0;


       System.out.println("Informe a temperatura em Celsius para fazer a conversão para Fahrenheit:");
       celsius = sc.nextInt();

       fah = (celsius * 1.8) + 32;

       System.out.printf("Temperatura em Fahrenheit: %.0fºF", fah);




    }

}
