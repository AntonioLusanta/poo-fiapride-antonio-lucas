package br.com.fiapride.main;

import br.com.fiapride.model.Passageiro;

public class SistemaPrincipal {

    public static void main(String[] args) {
        Passageiro passageiro1 = new Passageiro("Ana Silva", "222.222.222-22");
        System.out.println("Passageiro: " + passageiro1.nome + " | CPF: " + passageiro1.cpf + " | Saldo: " + passageiro1.saldo);
    }
}
