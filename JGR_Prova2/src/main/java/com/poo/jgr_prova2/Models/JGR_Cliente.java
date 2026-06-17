/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_prova2.Models;

import java.util.ArrayList;
import java.util.List;


public class JGR_Cliente {
    private int id;
    private String nome;
    private String cnpj;
 
    private List<JGR_OrdemServico> ordens = new ArrayList<>();

    
    

    public JGR_Cliente(int id, String nome, String cnpj) {
        this.id = id;
        this.nome = nome;
        this.cnpj = cnpj;
    }
     public JGR_Cliente() {
       
    }

     public List<JGR_OrdemServico> getOrdens() { return ordens; }
     
     public void setOrdens(List<JGR_OrdemServico> ordens) { this.ordens = ordens; }
     
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
     
     
    
}
