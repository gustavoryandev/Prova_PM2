/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prova_2.mavenproject1;

import java.util.ArrayList;

/**
 *
 * @author 1665149
 */
public class AluguelPremium extends Aluguel{
    private final boolean possuiMotorista = false;

    public AluguelPremium(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status, ArrayList<Veiculo> veiculos) {
        super(nomeCliente, quantidadeDias, valorTotal, status, veiculos);
    }

    

    @Override
    public void exibirDetalhes() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean possuiSeguroIncluso() {
        return true;
    }
    
}
