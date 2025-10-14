import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // 1. Cadastro do usuário
        System.out.println("--- Bem-vindo ao Sistema Bancário Simulado ---");
        System.out.print("Digite seu nome: ");
        String nome = leitor.nextLine();

        System.out.print("Digite seu sobrenome: ");
        String sobrenome = leitor.nextLine();

        System.out.print("Digite um código identificador da conta (4 dígitos): ");
        String codigoConta = leitor.nextLine();

        // 2. Depósito inicial
        double saldo = 0.0;
        boolean primeiroDeposito = false;
        while (!primeiroDeposito) {
            System.out.print("Digite o valor do depósito inicial: R$ ");
            if (leitor.hasNextDouble()) {
                double depositoInicial = leitor.nextDouble();
                if (depositoInicial > 0) {
                    saldo = depositoInicial;
                    primeiroDeposito = true;
                    System.out.println("Conta criada com sucesso! Saldo atual: R$ " + saldo);
                } else {
                    System.out.println("O valor do depósito deve ser maior que zero.");
                }
            } else {
                System.out.println("Entrada inválida! Por favor, digite um número.");
                leitor.next(); // Limpar entrada inválida
            }
        }

        // 3. Menu de opções
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- Menu de Opções ---");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar Saldo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            if (leitor.hasNextInt()) {
                opcao = leitor.nextInt();

                switch (opcao) {
                    case 1:
                        // Depósito
                        System.out.print("Digite o valor a depositar: ");
                        if (leitor.hasNextDouble()) {
                            double valorDeposito = leitor.nextDouble();
                            if (valorDeposito > 0) {
                                saldo += valorDeposito;
                                System.out.println("Depósito realizado com sucesso! Saldo atual: R$ " + saldo);
                            } else {
                                System.out.println("Valor inválido. O valor do depósito deve ser positivo.");
                            }
                        } else {
                            System.out.println("Entrada inválida. Tente novamente.");
                            leitor.next();
                        }
                        break;

                    case 2:
                        // Saque
                        System.out.print("Digite o valor a sacar: ");
                        if (leitor.hasNextDouble()) {
                            double valorSaque = leitor.nextDouble();
                            if (valorSaque > 0) {
                                if (valorSaque <= saldo) {
                                    saldo -= valorSaque;
                                    System.out.println("Saque realizado com sucesso! Saldo atual: R$ " + saldo);
                                } else {
                                    System.out.println("Saldo insuficiente! Você não tem o valor solicitado na conta.");
                                }
                            } else {
                                System.out.println("Valor inválido. O valor do saque deve ser positivo.");
                            }
                        } else {
                            System.out.println("Entrada inválida. Tente novamente.");
                            leitor.next();
                        }
                        break;

                    case 3:
                        // Consultar saldo
                        System.out.println("Saldo atual da conta: R$ " + saldo);
                        break;

                    case 0:
                        // Sair
                        System.out.println("Encerrando o sistema... Obrigado por utilizar nosso banco, " + nome + "!");
                        break;

                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                        break;
                }

            } else {
                System.out.println("Entrada inválida! Por favor, digite um número do menu.");
                leitor.next(); // Limpa a entrada inválida
            }
        }

        leitor.close();
    }
}
