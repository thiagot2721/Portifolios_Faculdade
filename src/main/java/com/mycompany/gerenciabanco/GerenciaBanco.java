/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gerenciabanco;

/**
 *
 * @author Usuario
 */
import java.util.Scanner;

public class GerenciaBanco {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double saldo = 100.00;

        System.out.print("Digite seu nome: ");
        String nome = entrada.nextLine();

        System.out.print("Digite seu Sobrenome: ");
        String sobreNome = entrada.nextLine();

        System.out.print("Digite seu CPF: ");
        String cpf = entrada.nextLine();

        System.out.println("CPF " + cpf + " Validado!");
        System.out.println("Olá, " + nome + " " + sobreNome + "! Seja bem-vindo.");
        System.out.println("----------------------------------------");
        System.out.println("Acessando sua conta... Aguarde 1 minuto!");
        System.out.println("----------------------------------------");

        String opcao; 
        do {
            System.out.println("\nDigite o numero da opção que deseja: ");
            System.out.println("(1-Consultar Saldo) (2-Realizar Deposito) (3-Realizar Saque) (4-Sair)");

            opcao = entrada.nextLine();
            System.out.println("Você escolheu a opção " + opcao + "!");

            if (opcao.equals("1")) {
                System.out.println("Seu saldo é de R$ " + saldo);
            } else if (opcao.equals("2")) {
                System.out.print("Digite o valor do seu depósito: ");
                double deposito = entrada.nextDouble();
                saldo += deposito;
                System.out.println("Depósito realizado. Novo saldo: R$ " + saldo);
                entrada.nextLine(); 
            } else if (opcao.equals("3")) {
                System.out.print("Digite o valor do seu saque: ");
                double saque = entrada.nextDouble();
                if (saque <= saldo) {
                    saldo -= saque;
                    System.out.println("Saque realizado. Novo saldo: R$ " + saldo);
                } else {
                    System.out.println("Saldo insuficiente!");
                }
                entrada.nextLine(); 
            } else if (opcao.equals("4")) {
                System.out.println("Encerrando atendimento... Agradecemos por usar o JavaBank!");
            } else {
                System.out.println("Erro, Opção inválida!");
            }

        } while (!opcao.equals("4"));

        entrada.close();
    }
}







