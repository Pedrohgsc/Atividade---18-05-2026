// Nome: Pedro Henrique Gripp Dos Santos Castro
// Matrícula: 123222027

import java.util.Scanner;

public class MonitorConsumo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double totalConsumo = 0;
        double maiorConsumo = 0;
        int contador = 0;

        System.out.println("=== Monitor de Consumo da Linha de Produção ===");
        System.out.println("(Digite um valor negativo para encerrar a coleta)\n");

        System.out.print("Consumo da máquina 1 (kWh): ");
        double consumo = sc.nextDouble();

        while (consumo >= 0) {
            totalConsumo += consumo;
            contador++;

            if (consumo > maiorConsumo) {
                maiorConsumo = consumo;
            }

            System.out.print("Consumo da máquina " + (contador + 1) + " (kWh): ");
            consumo = sc.nextDouble();
        }

        if (contador == 0) {
            System.out.println("Nenhum dado foi informado.");
            sc.close();
            return;
        }

        double media = totalConsumo / contador;

        System.out.println("\n=== Relatório Final ===");
        System.out.println("Máquinas monitoradas: " + contador);
        System.out.printf("Consumo total:        %.2f kWh%n", totalConsumo);
        System.out.printf("Consumo médio:        %.2f kWh%n", media);
        System.out.printf("Maior consumo:        %.2f kWh%n", maiorConsumo);
        System.out.println("======================");

        if (media > 500) {
            System.out.println("Atenção: Meta de sustentabilidade não atingida");
        } else {
            System.out.println("Consumo dentro do limite operacional");
        }

        sc.close();
    }
}