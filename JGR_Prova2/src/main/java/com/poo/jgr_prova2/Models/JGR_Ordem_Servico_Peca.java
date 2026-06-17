/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_prova2.Models;

/**
 *
 * @author julig
 */
public class JGR_Ordem_Servico_Peca {
    private  int id_ordem_servico;
    private int id_peca;
    private  int quantidade;
    private double preco_unitario_aplicado;

    public JGR_Ordem_Servico_Peca(int id_ordem_servico, int id_peca, int quantidade, double preco_unitario_aplicado) {
        this.id_ordem_servico = id_ordem_servico;
        this.id_peca = id_peca;
        this.quantidade = quantidade;
        this.preco_unitario_aplicado = preco_unitario_aplicado;
    }

    public JGR_Ordem_Servico_Peca() {
    }

    
    
    
    public int getId_ordem_servico() {
        return id_ordem_servico;
    }

    public void setId_ordem_servico(int id_ordem_servico) {
        this.id_ordem_servico = id_ordem_servico;
    }

    public int getId_peca() {
        return id_peca;
    }

    public void setId_peca(int id_peca) {
        this.id_peca = id_peca;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPreco_unitario() {
        return preco_unitario_aplicado;
    }

    public void setPreco_unitario(double preco_unitario_aplicado) {
        this.preco_unitario_aplicado = preco_unitario_aplicado;
    }
    
    
}


