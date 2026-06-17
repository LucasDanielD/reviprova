/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_prova2.CRUD;

import com.poo.jgr_prova2.BO.JGR_OficinaBO;
import com.poo.jgr_prova2.Models.JGR_OrdemServico;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_MenuPrincipal {
  
    private JGR_OficinaBO bo;
    

    public JGR_MenuPrincipal(JGR_OficinaBO bo) {
        this.bo = bo;
    }

    public void iniciar() {
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao = -1;

            while (opcao != 0) {
                System.out.println("\n--- OFICINA ---");
                System.out.println("1. Aplicar Peca em Ordem de Servico");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opcao: ");

                try {
                    opcao = Integer.parseInt(scanner.nextLine());

                    if (opcao == 1) {
                        executarFluxoAplicacaoPeca(scanner);
                    } else if (opcao != 0) {
                        System.out.println("Opcao invalida.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Erro: Digite um numero valido.");
                }
            }
            System.out.println("Sistema encerrado.");
        }
    }

    private void executarFluxoAplicacaoPeca(Scanner scanner) {
        try {
            System.out.print("Informe o CNPJ do Cliente: ");
            String cnpj = scanner.nextLine(); 
           
            List<JGR_OrdemServico> ordens = bo.listarOsPorCliente(bo.buscarClientePorCnpj(cnpj).getId());
            
            if (ordens.isEmpty()) {
                System.out.println("Nenhuma Ordem de Servico encontrada para este cliente.");
                return;
            }

            System.out.println("\n--- ORDENS DE SERVICO DO CLIENTE ---");
            for (JGR_OrdemServico os : ordens) {
                System.out.printf("ID OS: %d | Placa: %s | Status: %s | Custo: R$%.2f\n", 
                        os.getId(), os.getPlaca_veiculo(), os.getSatus(), os.getCusto_total());
            }

            System.out.print("\nDigite o ID da Ordem de Servico (OS): ");
            int idOs = Integer.parseInt(scanner.nextLine());

            System.out.print("Digite o ID da Peca a ser utilizada: ");
            int idPeca = Integer.parseInt(scanner.nextLine());

            System.out.print("Digite a quantidade de pecas a instalar: ");
            int qtd = Integer.parseInt(scanner.nextLine());
             bo.aplicarPecaNaOrdem(idOs, idPeca, qtd);
             

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        
    }
}
