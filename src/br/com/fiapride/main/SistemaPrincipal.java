package br.com.fiapride.main;

import br.com.fiapride.model.Carro;
import br.com.fiapride.model.Moto;
import br.com.fiapride.model.Veiculo;

import java.util.ArrayList;
import java.util.List;

public class SistemaPrincipal {

    public static void main(String[] args) {
        List<Veiculo> frota = new ArrayList<>();
        frota.add(new Carro("ABC-1234", "Honda Civic"));
        frota.add(new Moto("DEF-5678", "Honda CG 160"));

        System.out.println("--- RELATÓRIO DE AUTONOMIA DA FROTA ---");
        for (Veiculo veiculo : frota) {
            System.out.println("Veículo: " + veiculo.getModelo());
            veiculo.abastecer(50);
            System.out.println(veiculo.calcularAutonomia());
            System.out.println("---------------------------------------");
        }
    }
}
