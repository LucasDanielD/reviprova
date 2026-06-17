/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_prova2.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author julig
 */
public class JGR_Conexao {
    
  final private String driver  ="com.mysql.cj.jdbc.Driver";
  final private String url = "jdbc:mysql://localhost:3306/oficina";
  final private String usuario = "root";
  final String senha = "Root";
  
  public Connection conectar() {
      
      Connection conn = null;
      try{
          
          Class.forName(driver);
          conn = DriverManager.getConnection(url,usuario,senha);
                  
                 
      }
      catch(ClassNotFoundException ex){
          
         ex.printStackTrace();
      }
      
      catch(SQLException ex){
          ex.printStackTrace();
      }
      return conn;
  }

}
