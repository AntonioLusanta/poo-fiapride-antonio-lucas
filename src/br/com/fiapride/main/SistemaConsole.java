package br.com.fiapride.main;

import br.com.fiapride.model.Console;
import br.com.fiapride.model.ConsoleDeMesa;
import br.com.fiapride.model.ConsolePortatil;
import br.com.fiapride.model.Jogo;
import br.com.fiapride.model.Recarregavel;

import java.util.ArrayList;
import java.util.List;

public class SistemaConsole {

    public static void main(String[] args) {

        System.out.println("--- Teste do Projeto Pessoal: Console ---\n");

        ConsoleDeMesa meuConsole = new ConsoleDeMesa("Microsoft", "Xbox One X", "Digital", 480, true, true);
        ConsolePortatil meuPortatil = new ConsolePortatil("Nintendo", "Switch", "Digital", 64, false);

        System.out.println("\n--- Status dos Consoles ---");
        System.out.println("Console de Mesa: " + meuConsole.getFabricante() + " " + meuConsole.getGeracao() + " | Mídia: " + meuConsole.getTipoMidia() + " | 4K: " + meuConsole.isSuporta4K());
        System.out.println("Console Portátil: " + meuPortatil.getFabricante() + " " + meuPortatil.getGeracao() + " | Mídia: " + meuPortatil.getTipoMidia());

        System.out.println("\n--- Adicionando Armazenamento ---");
        meuConsole.adicionarArmazenamento(480);

        System.out.println("\n--- Baixando Jogos (Associação Console-Jogo) ---");
        Jogo halo = new Jogo("Halo Infinite", 70);
        Jogo zelda = new Jogo("Zelda: Tears of the Kingdom", 16);
        Jogo gigante = new Jogo("Microsoft Flight Simulator", 500);
        Jogo invalido = new Jogo("Jogo Quebrado", -10);

        meuConsole.baixarJogo(halo);
        meuPortatil.baixarJogo(zelda);
        meuConsole.baixarJogo(gigante);
        meuConsole.baixarJogo(invalido);

        System.out.println("\n--- Teste de Polimorfismo ---");
        List<Console> meusConsoles = new ArrayList<>();
        meusConsoles.add(meuConsole);
        meusConsoles.add(meuPortatil);

        for (Console c : meusConsoles) {
            c.exibirTipo();
        }

        System.out.println("\n--- Teste de Interface (Console Portátil é Recarregável) ---");
        meuPortatil.recarregar(80);
        System.out.println("Switch é Recarregavel? " + (meuPortatil instanceof Recarregavel));
        System.out.println("Xbox One X é Recarregavel? " + (meuConsole instanceof Recarregavel));
    }
}
