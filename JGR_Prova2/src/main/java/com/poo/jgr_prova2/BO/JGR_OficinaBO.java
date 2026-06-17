/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_prova2.BO;

import com.poo.jgr_prova2.DAO.JGR_OficinaDAO;
import com.poo.jgr_prova2.Models.JGR_Cliente;
import com.poo.jgr_prova2.Models.JGR_ItemOrdemServico;
import com.poo.jgr_prova2.Models.JGR_OrdemServico;
import com.poo.jgr_prova2.Models.JGR_PecaEstoque;
import com.poo.jgr_prova2.Util.JGR_Conexao;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * 
 */
public class JGR_OficinaBO {
       Connection conn;

        public JGR_OficinaBO() {
            conn = new JGR_Conexao().conectar();
        }
        JGR_OficinaDAO cDao = new JGR_OficinaDAO();
    
        
        
      public JGR_Cliente buscarClientePorCnpj(String cnpj) throws SQLException {
          return  cDao.buscarClientePorCnpj(cnpj);
      }
      
      
     public List<JGR_OrdemServico> listarOsPorCliente(int idCliente) throws SQLException {
         
       return  cDao.listarOsPorCliente(idCliente);
}
     public void aplicarPecaNaOrdem(int idOs, int idPeca, int qtd) throws SQLException {
    	    
    	    // ---------------------------------------------------------
    	    // PASSO 1: BUSCAR OS DADOS (Apenas UMA vez para economizar performance)
    	    // ---------------------------------------------------------
    	    JGR_OrdemServico o = cDao.buscarOsPorId(idOs);
    	    JGR_PecaEstoque e = cDao.buscarPecaPorId(idPeca);

    	    // Dica de segurança extra: Garantir que não vamos ter NullPointerException
    	    if (o == null || e == null) {
    	        System.out.println("Erro: Ordem de Serviço ou Peça não encontrada no banco de dados.");
    	        return; 
    	    }

    	    // ---------------------------------------------------------
    	    // PASSO 2: AS VALIDAÇÕES (O "Guarda" trabalha ANTES das alterações) 
    	    // ---------------------------------------------------------
    	    // Validação 1: Consulta da OS [cite: 34]
    	    if(o.getSatus().equalsIgnoreCase("FECHADA")) { 
    	        // Se o status dela for 'FECHADA', a operação deve ser bloqueada com a mensagem [cite: 35]
    	        System.out.println("Erro: Esta Ordem de Servico ja foi encerrada e nao pode receber novas pecas.");
    	        return; // O return encerra o método na hora, impedindo o código de continuar
    	    }
    	    
    	    // Validação 2: Consulta do Estoque [cite: 36]
    	    if(qtd <= 0 || qtd > e.getQuantidade_dis()) { 
    	        // Se a quantidade_disponivel for menor que a quantidade solicitada... operação bloqueada com a mensagem [cite: 37]
    	        System.out.println("Erro: Estoque insuficiente. Temos apenas " + e.getQuantidade_dis() + " unidades disponiveis.");
    	        return;
    	    }

    	    // ---------------------------------------------------------
    	    // PASSO 3: ALTERAÇÕES EM MEMÓRIA (A Matemática) [cite: 38]
    	    // (O código só chega aqui se passou pelas validações acima)
    	    // ---------------------------------------------------------
    	    
    	    // Configura o item da OS que será salvo na tabela associativa
    	    JGR_ItemOrdemServico ios = new JGR_ItemOrdemServico();
    	    ios.setOrdemServico(o);
    	    ios.setPeca(e);
    	    ios.setQuantidade(qtd);
    	    ios.setPrecoUnitarioAplicado(e.getPreco_unitario());
    	    
    	    // Atualiza a quantidade da peça
    	    e.setQuantidade_dis(e.getQuantidade_dis() - qtd);
    	    
    	    // Atualiza o custo total da OS
    	    o.setCusto_total(o.getCusto_total() + (qtd * e.getPreco_unitario()));
    	    
    	    // ---------------------------------------------------------
    	    // PASSO 4: SALVAR NO BANCO (A Atualização Tripla) [cite: 38]
    	    // ---------------------------------------------------------
    	    cDao.inserirItemOs(ios);       // 2. Registrar o Histórico em ordem_servico_peca [cite: 41]
    	    cDao.atualizarEstoquePeca(e);  // 1. Atualizar a Tabela peca_estoque [cite: 40]
    	    cDao.atualizarCustoOs(o);      // 3. Atualizar a Tabela ordem_servico [cite: 42]
    	    
    	    System.out.println("Sucesso! Peca aplicada, estoque deduzido e faturamento atualizado.");
    	}
     
     
     
    
}
     

