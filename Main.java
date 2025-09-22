import java.util.Scanner;
public class Main {
           // Exercício 1 - Olá Mundo
        public static void ex1() {
            System.out.println("Olá Mundo!");
        }

        // Exercício 2 - Exibir Nome
        public static void ex2() {
            System.out.println("Meu nome é João.");
        }

        // Exercício 3 - Nome e Idade
        public static void ex3() {
            System.out.println("Nome: Maria");
            System.out.println("Idade: 18");
        }

        // Exercício 4 - Soma fixa
        public static void ex4() {
            int a = 10, b = 20;
            System.out.println("A soma é: " + (a + b));
        }

        // Exercício 5 - Soma com entrada
        public static void ex5(Scanner entrada) {
            System.out.print("Digite o primeiro número: ");
            int n1 = entrada.nextInt();
            System.out.print("Digite o segundo número: ");
            int n2 = entrada.nextInt();
            System.out.println("A soma é: " + (n1 + n2));
        }

        // Exercício 6 - Par ou Ímpar
        public static void ex6(Scanner entrada) {
            System.out.print("Digite um número: ");
            int n = entrada.nextInt();
            if (n % 2 == 0) {
                System.out.println("O número é par.");
            } else {
                System.out.println("O número é ímpar.");
            }
        }

        // Exercício 7 - Maior de dois números
        public static void ex7(Scanner entrada) {
            System.out.print("Digite o primeiro número: ");
            int n1 = entrada.nextInt();
            System.out.print("Digite o segundo número: ");
            int n2 = entrada.nextInt();

            if (n1 > n2) {
                System.out.println("O maior é: " + n1);
            } else if (n2 > n1) {
                System.out.println("O maior é: " + n2);
            } else {
                System.out.println("Os dois são iguais.");
            }
        }

        // Exercício 8 - Tabuada
        public static void ex8(Scanner entrada) {
            System.out.print("Digite um número para ver a tabuada: ");
            int n = entrada.nextInt();

            for (int i = 1; i <= 10; i++) {
                System.out.println(n + " x " + i + " = " + (n * i));
            }
        }

        // Exercício 9 - Contagem
        public static void ex9(Scanner entrada) {
            System.out.print("Digite um número: ");
            int n = entrada.nextInt();

            for (int i = 1; i <= n; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

        // Exercício 10 - Calculadora
        public static void ex10(Scanner entrada) {
            System.out.print("Digite o primeiro número: ");
            double n1 = entrada.nextDouble();
            System.out.print("Digite o segundo número: ");
            double n2 = entrada.nextDouble();

            System.out.print("Digite a operação (+ - * /): ");
            char op = entrada.next().charAt(0);

            double resultado;
            switch (op) {
                case '+':
                    resultado = n1 + n2;
                    break;
                case '-':
                    resultado = n1 - n2;
                    break;
                case '*':
                    resultado = n1 * n2;
                    break;
                case '/':
                    if (n2 != 0) {
                        resultado = n1 / n2;
                    } else {
                        System.out.println("Erro: divisão por zero!");
                        return;
                    }
                    break;
                default:
                    System.out.println("Operação inválida.");
                    return;
            }
            System.out.println("Resultado: " + resultado);
        }

        // Programa Principal com Menu
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);
            int opcao;

            do {
                System.out.println("\n=== MENU DE EXERCÍCIOS ===");
                System.out.println("1 - Olá Mundo");
                System.out.println("2 - Exibir Nome");
                System.out.println("3 - Nome e Idade");
                System.out.println("4 - Soma fixa");
                System.out.println("5 - Soma com entrada");
                System.out.println("6 - Par ou Ímpar");
                System.out.println("7 - Maior de dois números");
                System.out.println("8 - Tabuada");
                System.out.println("9 - Contagem");
                System.out.println("10 - Calculadora");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");
                opcao = entrada.nextInt();

                switch (opcao) {
                    case 1: ex1(); break;
                    case 2: ex2(); break;
                    case 3: ex3(); break;
                    case 4: ex4(); break;
                    case 5: ex5(entrada); break;
                    case 6: ex6(entrada); break;
                    case 7: ex7(entrada); break;
                    case 8: ex8(entrada); break;
                    case 9: ex9(entrada); break;
                    case 10: ex10(entrada); break;
                    case 0: System.out.println("Encerrando..."); break;
                    default: System.out.println("Opção inválida!");
                }

            } while (opcao != 0);

            entrada.close();
        }
    }
