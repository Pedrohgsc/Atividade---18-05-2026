// Nome: Pedro Henrique Gripp Dos Santos Castro
// Matrícula: 123222027

/*
 * ============================================================
 *  VARIÁVEIS, TIPOS E LÓGICA DO PROGRAMA
 * ============================================================
 *
 *  VARIÁVEIS:
 *  - sc                (Scanner)  -> leitura dos dados do teclado
 *  - i                 (int)      -> contador do loop (1 a 10)
 *  - peso              (double)   -> peso do pacote em kg
 *  - regiao            (int)      -> código da região (1, 2 ou 3)
 *  - tarifaPorKg       (double)   -> tarifa definida com base na região
 *  - fretePacote       (double)   -> frete calculado para o pacote atual
 *  - totalArrecadado   (double)   -> soma do frete de todos os pacotes
 *
 *  LÓGICA:
 *  1. Inicializa totalArrecadado = 0
 *  2. Loop de 10 iterações (for i = 1 até 10):
 *       a. Lê o peso do pacote
 *       b. Lê o código da região de destino
 *       c. Define tarifaPorKg:
 *            - Região 1 (Norte)   -> R$ 15,00/kg
 *            - Região 2 (Sul)     -> R$ 10,00/kg
 *            - Região 3 (Demais)  -> R$ 12,00/kg
 *       d. Calcula fretePacote = peso * tarifaPorKg
 *       e. Se peso > 30 kg -> aplica adicional de 20%:
 *            fretePacote = fretePacote * 1.20
 *       f. Soma fretePacote ao totalArrecadado
 *  3. Exibe o valor total arrecadado
 * ============================================================
 */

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
