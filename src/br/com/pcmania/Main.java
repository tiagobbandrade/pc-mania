package br.com.pcmania;

import br.com.pcmania.cliente.Cliente;
import br.com.pcmania.computador.Computador;
import br.com.pcmania.helpers.ProcessarPedido;
import br.com.pcmania.helpers.Promocao;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== PC MANIA - SISTEMA DE COMPRAS ===");
        System.out.println("Digite o nome: ");
        String nome = sc.nextLine();
        System.out.println("Digite o CPF: ");
        String cpf = sc.nextLine();
        Cliente cliente = new Cliente(nome, cpf);

        System.out.println();
        System.out.println("=== PROMOÇÕES DISPONÍVEIS ===");
        System.out.println("1 - Promoção 1 (Apple)");
        System.out.println("2 - Promoção 2 (Samsung)");
        System.out.println("3 - Promoção 3 (Dell)");
        System.out.println("0 - Finalizar compra");
        System.out.println("Digite o código da promoção desejada: ");
        System.out.println();

        int opcao = sc.nextInt();
        do {
            Computador escolhido = Promocao.escolherPromocao(opcao);
            if(escolhido != null) {
                cliente.addComputador(escolhido);
                System.out.println("Computador adicionado ao carrinho!");
            } else {
                System.out.println("Código inválido! Tente novamente.");
            }

            System.out.println();
            System.out.println("Digite o código da próxima promoção (ou 0 para finalizar): ");
            opcao = sc.nextInt();
        } while (opcao != 0);

        System.out.println("=== INFORMAÇÕES DO CLIENTE ===");
        System.out.println("Nome: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println();

        System.out.println("=== COMPUTADORES COMPRADOS ===");
        for(Computador computador : cliente.getComputadores()){
            if(computador != null) {
                computador.mostraPCConfigs();
            }
        }

        System.out.println("=== TOTAL DA COMPRA ===");
        System.out.println("Total: R$ " + cliente.calculaTotalCompra());
        System.out.println();

        ProcessarPedido.processar(cliente.getComputadores());

        sc.close();
    }
}
