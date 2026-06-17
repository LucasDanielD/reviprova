/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_prova2.Models;

/**
 *
 * @author julig
 */
public class JGR_ItemOrdemServico {
    private JGR_OrdemServico ordemServico;
    private JGR_PecaEstoque peca;
    private int quantidade;
    private double precoUnitarioAplicado;   

    public JGR_ItemOrdemServico() {
    }
 
    public JGR_OrdemServico getOrdemServico() { 
        return ordemServico;
    } 
    public void setOrdemServico(JGR_OrdemServico ordemServico) { 
       this.ordemServico = ordemServico;
    } 
    public JGR_PecaEstoque getPeca() {
        return peca;
    } 
    public void setPeca(JGR_PecaEstoque peca) {
        this.peca = peca;
    } 
    public int getQuantidade() { 
        return quantidade;
    } 
    public void setQuantidade(int quantidade) { 
        this.quantidade = quantidade;
    } 
    public double getPrecoUnitarioAplicado() {
        return precoUnitarioAplicado;
    } 
    public void setPrecoUnitarioAplicado(double precoUnitarioAplicado) { this.precoUnitarioAplicado = precoUnitarioAplicado;
}
}
