/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.jgr_prova2;

import com.poo.jgr_prova2.BO.JGR_OficinaBO;
import com.poo.jgr_prova2.CRUD.JGR_MenuPrincipal;
import com.poo.jgr_prova2.Util.JGR_Conexao;
import java.sql.Connection;

/**
 *
 * @author julig
 */
public class JGR_Prova2 {

    public static void main(String[] args) {
        Connection conn = new JGR_Conexao().conectar();
        
        JGR_OficinaBO oBO = new JGR_OficinaBO();
        
        JGR_MenuPrincipal menuPrincipal = new JGR_MenuPrincipal(oBO);
        menuPrincipal.iniciar();
    }
}
