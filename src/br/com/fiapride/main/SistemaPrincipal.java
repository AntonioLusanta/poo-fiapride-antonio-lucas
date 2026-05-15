package br.com.fiapride.main;

import br.com.fiapride.model.Carro;
import br.com.fiapride.model.CarroEletrico;
import br.com.fiapride.model.Celular;
import br.com.fiapride.model.Moto;
import br.com.fiapride.model.Passageiro;
import br.com.fiapride.model.Recarregavel;
import br.com.fiapride.model.Veiculo;
import br.com.fiapride.model.Viagem;

import java.util.ArrayList;
import java.util.List;

public class SistemaPrincipal {

    public static void main(String[] args) {

        System.out.println("--- Iniciando o Sistema FiapRide ---\n");

        Passageiro passageiro1 = new Passageiro("Ana Silva", "222.222.222-22");
        System.out.println(">>> Recarga Passageiro 1:");
        passageiro1.adicionarSaldo(50.0);

        Passageiro passageiro2 = new Passageiro("Carlos Souza", "333.333.333-33");
        System.out.println(">>> Recarga Passageiro 2:");
        passageiro2.adicionarSaldo(12.5);

        System.out.println("\n--- Status dos Passageiros ---");
        System.out.println("Passageiro: " + passageiro1.getNome() + " | Saldo: R$ " + passageiro1.getSaldo() + " | CPF: " + passageiro1.getCpf());
        System.out.println("Passageiro: " + passageiro2.getNome() + " | Saldo: R$ " + passageiro2.getSaldo() + " | CPF: " + passageiro2.getCpf());

        System.out.println("\n--- Realizando Viagens ---");
        System.out.println("Pagando viagem do passageiro 1 (Ana)...");
        passageiro1.pagarViagem(20.0);

        System.out.println("\nPagando viagem do passageiro 2 (Carlos)...");
        passageiro2.pagarViagem(20.0);

        System.out.println("\n--- Criando Frota ---");
        Carro uberX = new Carro("ABC-1234", "Chevrolet Onix");
        Moto mottu = new Moto("DEF-5678", "Honda CG 160");
        mottu.setIsEletrica(false);

        System.out.println("\n--- Associando Viagem ---");
        Viagem viagemDaAna = new Viagem("Avenida Paulista, 1000", passageiro1, uberX);
        viagemDaAna.exibirResumo();

        System.out.println("--- RELATÓRIO DE AUTONOMIA DA FROTA ---");
        List<Veiculo> frota = new ArrayList<>();
        frota.add(uberX);
        frota.add(mottu);

        for (Veiculo veiculo : frota) {
            System.out.println("Veículo: " + veiculo.getModelo());
            veiculo.exibirTipo();
            veiculo.abastecer(50);
            System.out.println(veiculo.calcularAutonomia());
            System.out.println("---------------------------------------");
        }

        System.out.println("\n=== Teste de Interfaces ===");
        CarroEletrico tesla = new CarroEletrico("TES-9999", "Tesla Model 3");
        Celular iphone = new Celular("iPhone 15");

        Recarregavel[] recarregaveis = new Recarregavel[] { tesla, iphone };

        System.out.println("\n=== Recarregando Tudo ===");
        for (Recarregavel r : recarregaveis) {
            r.recarregar(85);
            System.out.println("---");
        }

        System.out.println("\n=== Múltiplos Tipos ===");
        System.out.println("Tesla é um Veiculo? " + (tesla instanceof Veiculo));
        System.out.println("Tesla é Recarregavel? " + (tesla instanceof Recarregavel));
        System.out.println("Celular é um Veiculo? " + (Veiculo.class.isInstance(iphone)));
        System.out.println("Celular é Recarregavel? " + (iphone instanceof Recarregavel));

        System.out.println("\n=== Autonomia do Carro Elétrico ===");
        System.out.println(tesla.calcularAutonomia());

        System.out.println("\n=== Bateria do Celular ===");
        System.out.println(iphone.getNivelBateria());
    }
}
