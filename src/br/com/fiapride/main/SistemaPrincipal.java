package br.com.fiapride.main;

import br.com.fiapride.model.Passageiro;
import br.com.fiapride.model.Veiculo;

public class SistemaPrincipal {

    public static void main(String[] args) {
        System.out.println("--- Iniciando o Sistema FiapRide ---\n");

        Passageiro passageiro1 = new Passageiro("Ana Silva", "222.222.222-22");
        passageiro1.adicionarSaldo(50.0);

        Veiculo meuCarro = new Veiculo("ABC-1234", "Toyota Corolla");
        System.out.println("Veículo registrado: " + meuCarro.getModelo() + " | Placa: " + meuCarro.getPlaca());
    }
}
