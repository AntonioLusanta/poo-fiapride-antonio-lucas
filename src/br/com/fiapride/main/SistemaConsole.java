package br.com.fiapride.main;

import br.com.fiapride.model.ConsoleDeMesa;
import br.com.fiapride.model.Jogo;

public class SistemaConsole {

    public static void main(String[] args) {
        System.out.println("--- Teste do Projeto Pessoal: Console ---\n");

        ConsoleDeMesa meuConsole = new ConsoleDeMesa("Microsoft", "Xbox One X", "Digital", 480, true, true);
        System.out.println("Console: " + meuConsole.getFabricante() + " " + meuConsole.getGeracao() + " | 4K: " + meuConsole.isSuporta4K());

        Jogo halo = new Jogo("Halo Infinite", 70);
        meuConsole.baixarJogo(halo);
    }
}
