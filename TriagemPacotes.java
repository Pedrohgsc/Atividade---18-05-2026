// Nome: Pedro Henrique Gripp Dos Santos Castro
// Matrícula: 123222027

import java.util.Scanner;

public class TriagemPacotes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double totalArrecadado = 0;

        System.out.println("=== Sistema de Triagem de Encomendas ===");
        System.out.println("Regiões: 1 = Norte | 2 = Sul | 3 = Demais\n");

        for (int i = 1; i <= 10; i++) {
            System.out.println("--- Pacote " + i + " ---");

            System.out.print("Peso (kg): ");
            double peso = sc.nextDouble();

            System.out.print("Código da região (1, 2 ou 3): ");
            int regiao = sc.nextInt();

            // Define a tarifa conforme a região
            double tarifaPorKg;
            if (regiao == 1) {
                tarifaPorKg = 15.0;
            } else if (regiao == 2) {
                tarifaPorKg = 10.0;
            } else {
                tarifaPorKg = 12.0;
            }

            double fretePacote = peso * tarifaPorKg;

            // Aplica adicional de 20% para pacotes acima de 30 kg
            if (peso > 30) {
                fretePacote = fretePacote * 1.20;
                System.out.println("(Taxa de excesso de peso aplicada: +20%)");
            }

            System.out.printf("Frete do pacote: R$ %.2f%n%n", fretePacote);
            totalArrecadado += fretePacote;
        }

        System.out.println("========================================");
        System.out.printf("Valor total arrecadado: R$ %.2f%n", totalArrecadado);
        System.out.println("========================================");

        sc.close();
    }
}
