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
 * @author julig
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
     public  void aplicarPecaNaOrdem(int idOs,  int idPeca, int qtd) throws SQLException{
         
         JGR_ItemOrdemServico ios = new JGR_ItemOrdemServico ();
            
         ios.setOrdemServico(cDao.buscarOsPorId(idOs));
         ios.setPeca(cDao.buscarPecaPorId(idPeca));
         ios.setQuantidade(qtd);
         ios.setPrecoUnitarioAplicado(cDao.buscarPecaPorId(idPeca).getPreco_unitario());
        
         
         JGR_PecaEstoque e = new JGR_PecaEstoque();
          e = cDao.buscarPecaPorId(idPeca);
          e.setQuantidade_dis(e.getQuantidade_dis()- qtd);
         
         JGR_OrdemServico o = new JGR_OrdemServico();
         o = cDao.buscarOsPorId(idOs);
         o.setCusto_total(o.getCusto_total()+ (qtd * e.getPreco_unitario()));
         
         if(o.getSatus().equals("FECHADA")){
             System.out.println("Erro a O.S se encontra com o Status fechada");
             return;
         }
         
         if(!(qtd > 0 &&  qtd <= e.getQuantidade_dis())){
             System.out.println("Erro  a quantidade não pode ser maior que a quantidade Disponivel");
             return;
         }
         cDao.inserirItemOs(ios); 
         cDao.atualizarEstoquePeca(e);
         cDao.atualizarCustoOs(o);
         System.out.println("Sucesso! Peca aplicada, estoque deduzido e faturamento atualizado.");
                 
     }
     
     
     
    
}
     

