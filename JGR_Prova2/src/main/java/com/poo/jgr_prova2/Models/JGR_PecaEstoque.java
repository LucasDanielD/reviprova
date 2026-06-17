/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_prova2.Models;

/**
 *
 * @author julig
 */
public class JGR_PecaEstoque {
    private int id;
    private String nome_peca;
    private  double preco_unitario;
    private int quantidade_dis;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome_peca() {
        return nome_peca;
    }

    public void setNome_peca(String nome_peca) {
        this.nome_peca = nome_peca;
    }

    public double getPreco_unitario() {
        return preco_unitario;
    }

    public void setPreco_unitario(double preco_unitario) {
        this.preco_unitario = preco_unitario;
    }

    public int getQuantidade_dis() {
        return quantidade_dis;
    }

    public void setQuantidade_dis(int quantidade_dis) {
        this.quantidade_dis = quantidade_dis;
    }

    
    
}