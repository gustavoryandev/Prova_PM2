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
public class AluguelBasico extends Aluguel{
    private final boolean possuiMotorista = false;

    public AluguelBasico(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status, ArrayList<Veiculo> veiculos) {
        super(nomeCliente, quantidadeDias, valorTotal, status, veiculos);
    }


    @Override
    public void exibirDetalhes() {
        for (int i = 0; i < veiculos.size(); i++) {
            System.out.println("Placa veiculo: " + veiculos.get(i).getPlaca());
            System.out.println("Placa veiculo: " + veiculos.get(i).getAnoFabricacao());
            System.out.println("Placa veiculo: " + veiculos.get(i).getModelo());
            System.out.println("Placa veiculo: " + veiculos.get(i).getQuilometragem());
            System.out.println("Placa veiculo: " + veiculos.get(i).getStatus());
            System.out.println("Placa veiculo: " + veiculos.get(i).getValorDiaria());
        }
    }

    @Override
    public boolean possuiSeguroIncluso() {
        return false;
    }
    
}
