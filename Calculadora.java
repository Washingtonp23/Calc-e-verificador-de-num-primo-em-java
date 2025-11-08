import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Uma calculadora multifuncional que inclui:
 * 1. Operações básicas (+, -, *, /) com verificação de erros.
 * 2. Um verificador de primalidade otimizado.
 * 3. Um gerador de números primos usando o Crivo de Eratóstenes.
 */
public class Calculadora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean executando = true;

        while (executando) {
            System.out.println("\n--- Menu Principal da Calculadora ---");
            System.out.println("1. Calculadora Básica");
            System.out.println("2. Verificar se um número é Primo (Otimizado)");
            System.out.println("3. Gerar Primos (Crivo de Eratóstenes)");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                int escolha = scanner.nextInt();

                switch (escolha) {
                    case 1:
                        executarCalculadoraBasica(scanner);
                        break;
                    case 2:
                        verificarPrimoOtimizado(scanner);
                        break;
                    case 3:
                        gerarPrimosCrivo(scanner);
                        break;
                    case 4:
                        executando = false;
                        System.out.println("Obrigado por usar a calculadora. Saindo...");
                        break;
                    default:
                        System.out.println("Opção inválida. Por favor, tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite um número.");
                scanner.next(); // Limpa o buffer do scanner
            }
        }

        scanner.close();
    }

    /**
     * Módulo 1: Calculadora Básica
     * Inclui um "verificador básico" para divisão por zero e entradas não
     * numéricas.
     */
    private static void executarCalculadoraBasica(Scanner scanner) {
        try {
            System.out.print("Digite o primeiro número: ");
            double num1 = scanner.nextDouble();

            System.out.print("Digite o operador (+, -, *, /): ");
            char operador = scanner.next().charAt(0);

            System.out.print("Digite o segundo número: ");
            double num2 = scanner.nextDouble();

            double resultado = 0;
            boolean operacaoValida = true;

            switch (operador) {
                case '+':
                    resultado = num1 + num2;
                    break;
                case '-':
                    resultado = num1 - num2;
                    break;
                case '*':
                    resultado = num1 * num2;
                    break;
                case '/':
                    // Verificador Básico: Checagem de divisão por zero
                    if (num2 == 0) {
                        System.out.println("Erro: Divisão por zero não é permitida.");
                        operacaoValida = false;
                    } else {
                        resultado = num1 / num2;
                    }
                    break;
                default:
                    System.out.println("Erro: Operador inválido.");
                    operacaoValida = false;
            }

            if (operacaoValida) {
                System.out.printf("Resultado: %.2f %c %.2f = %.2f\n", num1, operador, num2, resultado);
            }

        } catch (InputMismatchException e) {
            // Verificador Básico: Checagem de entrada não numérica
            System.out.println("Erro: Entrada inválida. Por favor, digite apenas números.");
            scanner.next(); // Limpa o buffer
        }
    }

    /**
     * Módulo 2: Verificador de Primo Otimizado
     * Pede um número e verifica se ele é primo usando um método otimizado.
     */
    private static void verificarPrimoOtimizado(Scanner scanner) {
        try {
            System.out.print("Digite um número para verificar se é primo: ");
            long numero = scanner.nextLong();

            if (isPrimoOtimizado(numero)) {
                System.out.println(numero + " é um número primo.");
            } else {
                System.out.println(numero + " não é um número primo.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Por favor, digite um número inteiro.");
            scanner.next(); // Limpa o buffer
        }
    }

    /**
     * Função auxiliar para o Módulo 2.
     * Implementa um "verificador otimizado" de primalidade.
     * 1. Trata casos básicos (menor ou igual a 1, 2, 3).
     * 2. Exclui todos os números pares (exceto 2).
     * 3. Verifica divisores ímpares apenas até a raiz quadrada do número.
     */
    private static boolean isPrimoOtimizado(long n) {
        // Casos base
        if (n <= 1)
            return false;
        if (n <= 3)
            return true;

        // Elimina números pares e múltiplos de 3
        if (n % 2 == 0 || n % 3 == 0)
            return false;

        // Verifica apenas divisores ímpares a partir de 5
        // Só precisamos checar até a raiz quadrada de n
        // Incrementamos i em 6 (i = 5, 11, 17...) pois todos os primos
        // maiores que 3 são da forma 6k ± 1.
        for (long i = 5; i * i <= n; i = i + 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }

        return true;
    }

    /**
     * Módulo 3: Gerador de Primos (Crivo de Eratóstenes)
     * Gera todos os números primos até um limite 'n' especificado.
     */
    private static void gerarPrimosCrivo(Scanner scanner) {
        try {
            System.out.print("Digite o número limite para gerar primos (ex: 100): ");
            int n = scanner.nextInt();

            if (n < 2) {
                System.out.println("Não há números primos até " + n);
                return;
            }

            // 1. Cria um array booleano "primo[0..n]"
            boolean[] primo = new boolean[n + 1];

            // 2. Inicializa todas as entradas como 'true' (potencialmente primos)
            Arrays.fill(primo, true);

            // 3. O Crivo
            for (int p = 2; p * p <= n; p++) {
                // Se primo[p] não foi alterado, então é um primo
                if (primo[p]) {
                    // Atualiza todos os múltiplos de p (começando de p*p)
                    // como 'false' (não primos)
                    for (int i = p * p; i <= n; i += p) {
                        primo[i] = false;
                    }
                }
            }

            // 4. Imprime os números primos
            System.out.println("Números primos até " + n + ":");
            for (int i = 2; i <= n; i++) {
                if (primo[i]) {
                    System.out.print(i + " ");
                }
            }
            System.out.println(); // Nova linha no final

        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Por favor, digite um número inteiro positivo.");
            scanner.next(); // Limpa o buffer
        } catch (NegativeArraySizeException e) {
            System.out.println("Erro: O limite não pode ser negativo.");
        }
    }
}