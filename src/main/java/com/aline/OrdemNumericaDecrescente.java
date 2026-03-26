package com.aline;

import java.util.Scanner;

public class OrdemNumericaDecrescente {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int n1 = scanner.nextInt();
        System.out.print("Digite o segundo número: ");
        int n2 = scanner.nextInt();

        System.out.print("Digite 1 para PAR e 2 para ÍMPAR: ");
        int opcao = scanner.nextInt();

        System.out.println("Resultado: ");

        if (n2 < n1) {
            System.out.println("O segundo número deve ser maior que o primeiro!");
            return;
        }

        for (int i = n2; i >= n1; i--) {

            if (opcao == 1 && i % 2 == 0) {
                System.out.println(i);
            } else if (opcao == 2 && i % 2 != 0) {
                System.out.println(i);
            }
        }
        scanner.close();
    }
}