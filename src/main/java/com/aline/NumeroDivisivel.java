package com.aline;

import java.util.Scanner;

public class NumeroDivisivel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número inicial: ");
        int inicial = scanner.nextInt();

        while (true) {

            System.out.print("Digite um número: ");
            int numero = scanner.nextInt();

            if (numero < inicial) {
                System.out.println("Número ignorado (menor que o inicial)");
                continue;
            }

            if (numero % inicial != 0) {
                System.out.println("Número não é divisível. Encerrando...");
                break;
            }
            System.out.println("Número válido e divisível");
        }
        scanner.close();
    }
}
