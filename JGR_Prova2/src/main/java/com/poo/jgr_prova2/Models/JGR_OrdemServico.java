/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_prova2.Models;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_OrdemServico {
    private int id;
    private String placa_veiculo;
    private String satus;
    private double custo_total;
    private JGR_Cliente cliente;
    private List<JGR_ItemOrdemServico> itens = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    

    public String getPlaca_veiculo() {
        return placa_veiculo;
    }

    public void setPlaca_veiculo(String placa_veiculo) {
        this.placa_veiculo = placa_veiculo;
    }

    public String getSatus() {
        return satus;
    }

    public void setSatus(String satus) {
        this.satus = satus;
    }

    public double getCusto_total() {
        return custo_total;
    }

    public void setCusto_total(double custo_total) {
        this.custo_total = custo_total;
    }

    public JGR_Cliente getCliente() {
        return cliente;
    }

    public void setCliente(JGR_Cliente cliente) {
        this.cliente = cliente;
    }
    
    
    
    
}
