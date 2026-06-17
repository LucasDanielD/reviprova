/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_prova2.DAO;

import com.poo.jgr_prova2.Models.JGR_Cliente;
import com.poo.jgr_prova2.Models.JGR_ItemOrdemServico;
import com.poo.jgr_prova2.Models.JGR_OrdemServico;
import com.poo.jgr_prova2.Models.JGR_PecaEstoque;
import com.poo.jgr_prova2.Util.JGR_Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_OficinaDAO {
      Connection conn;

    public JGR_OficinaDAO() 
    { 
        conn = new JGR_Conexao().conectar(); 
    }

    

    public JGR_Cliente buscarClientePorCnpj(String cnpj) throws SQLException {
         
        ResultSet rs;
        JGR_Cliente cliente = null;

        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM cliente where cnpj = ?");
            stmt.setString(1, cnpj);
            
            rs = stmt.executeQuery();
            
            if (rs.next()) {
               cliente = getCliente(rs);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return cliente;
    }
    
       public JGR_Cliente getCliente(ResultSet rs) throws SQLException {
        JGR_Cliente c = new JGR_Cliente();
        c.setId(rs.getInt("id"));
        c.setNome(rs.getString("nome"));
        c.setCnpj(rs.getString("cnpj"));
      
        return c;
    }
    

    public List<JGR_OrdemServico> listarOsPorCliente(int idCliente) throws SQLException {
        
            List<JGR_OrdemServico> lst = new ArrayList<>();
    try {
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM ordem_servico WHERE  id_cliente = ?");
        ps.setInt(1, idCliente);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lst.add(getOrdem(rs));
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return lst;
}
       
    

    public JGR_OrdemServico buscarOsPorId(int id) throws SQLException {
         ResultSet rs;
       JGR_OrdemServico ordem = null;

        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM ordem_servico where id = ?");
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if (rs.next()) {
               ordem = getOrdem(rs);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return ordem;
    }
       
    

    public JGR_PecaEstoque buscarPecaPorId(int id) throws SQLException {
         ResultSet rs;
       JGR_PecaEstoque peca = null;

        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM peca_estoque where id = ?");
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if (rs.next()) {
               peca = getPeca(rs);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return peca;
    }
       
      
    

    public void atualizarEstoquePeca(JGR_PecaEstoque p) throws SQLException {
         try{   
        PreparedStatement stmt = conn.prepareStatement(
            "UPDATE  peca_estoque  SET quantidade_disponivel =? WHERE  id = ?");
       
         stmt.setInt(1, p.getQuantidade_dis());
         stmt.setInt(2, p.getId());
         
        
         stmt.executeUpdate();
        
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
}
        
    

    public void inserirItemOs(JGR_ItemOrdemServico ios) throws SQLException {
        String sql = "INSERT INTO ordem_servico_peca (id_ordem_servico, id_peca, quantidade, preco_unitario_aplicado) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ios.getOrdemServico().getId());
            stmt.setInt(2, ios.getPeca().getId());
            stmt.setInt(3, ios.getQuantidade());
            stmt.setDouble(4, ios.getPrecoUnitarioAplicado());
            stmt.executeUpdate();
        }
    }

    public void atualizarCustoOs(JGR_OrdemServico os) throws SQLException {
         try{   
        PreparedStatement stmt = conn.prepareStatement(
            "UPDATE  ordem_servico  SET   custo_total =?  WHERE  id = ?");
       
         stmt.setDouble(1,os.getCusto_total());
         stmt.setInt(2,os.getId());            
         stmt.executeUpdate();
        
    } catch (SQLException ex) {
        ex.printStackTrace();
    }

        
    } 
    
    public JGR_OrdemServico getOrdem (ResultSet rs) throws SQLException {
        JGR_OrdemServico o = new JGR_OrdemServico ();
        o.setId(rs.getInt("id"));
        o.setPlaca_veiculo(rs.getString("placa_veiculo"));
        o.setSatus(rs.getString("status"));
        o.setCusto_total(rs.getDouble("custo_total"));
        
        return o;
    }
     public JGR_PecaEstoque getPeca (ResultSet rs) throws SQLException {
      JGR_PecaEstoque p = new JGR_PecaEstoque ();
        p.setId(rs.getInt("id"));
        p.setNome_peca(rs.getString("nome_peca"));
        p.setPreco_unitario(rs.getDouble("preco_unitario"));
        p.setQuantidade_dis(rs.getInt("quantidade_disponivel"));
        
        return p;
    }


}