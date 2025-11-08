import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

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
                scanner.next(); 
            }
        }

        scanner.close();
    }

   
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
            scanner.next(); 
        }
    }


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


    private static boolean isPrimoOtimizado(long n) {
        // Casos base
        if (n <= 1)
            return false;
        if (n <= 3)
            return true;

    
        if (n % 2 == 0 || n % 3 == 0)
            return false;

       
        for (long i = 5; i * i <= n; i = i + 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }

        return true;
    }

    private static void gerarPrimosCrivo(Scanner scanner) {
        try {
            System.out.print("Digite o número limite para gerar primos (ex: 100): ");
            int n = scanner.nextInt();

            if (n < 2) {
                System.out.println("Não há números primos até " + n);
                return;
            }

    
            boolean[] primo = new boolean[n + 1];

            
            Arrays.fill(primo, true);

            // 3. O Crivo
            for (int p = 2; p * p <= n; p++) {
                
                if (primo[p]) {
                    
                    for (int i = p * p; i <= n; i += p) {
                        primo[i] = false;
                    }
                }
            }

            System.out.println("Números primos até " + n + ":");
            for (int i = 2; i <= n; i++) {
                if (primo[i]) {
                    System.out.print(i + " ");
                }
            }
            System.out.println(); 

        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Por favor, digite um número inteiro positivo.");
            scanner.next(); 
        } catch (NegativeArraySizeException e) {
            System.out.println("Erro: O limite não pode ser negativo.");
        }
    }

}
