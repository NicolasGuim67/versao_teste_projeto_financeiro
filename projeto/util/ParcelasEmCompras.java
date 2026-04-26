package com.logica.financeira.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ParcelasEmCompras {

    public static void main(String[] args) {
        List<Integer> vezes = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            vezes.add(i);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Número de parcelas (1-12): ");
        int opcao = scanner.nextInt();
        System.out.print("Valor total: ");
        double valor = scanner.nextDouble();

        if (vezes.contains(opcao)) {
            BigDecimal total = new BigDecimal(String.valueOf(valor));
            BigDecimal divisor = new BigDecimal(String.valueOf(opcao));
            BigDecimal valorParcela = total.divide(divisor, 2, RoundingMode.HALF_DOWN);
            System.out.println("Valor por parcela: R$ " + valorParcela);
        } else {
            System.out.println("Opção inválida! Escolha entre 1 e 12.");
        }

        scanner.close();
    }
}
