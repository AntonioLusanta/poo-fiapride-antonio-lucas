package br.com.fiapride.main;

import br.com.fiapride.model.Console;

public class SistemaConsole {

    public static void main(String[] args) {
        System.out.println("--- Teste do Projeto Pessoal: Console ---\n");

        Console meuConsole = new Console("Microsoft", "Xbox One X", "Digital", 480, true);
        System.out.println("Meu console: " + meuConsole.getFabricante() + " " + meuConsole.getGeracao());

        meuConsole.adicionarArmazenamento(480);
        meuConsole.baixarJogo(300);
        meuConsole.baixarJogo(0.5);
        meuConsole.baixarJogo(500);
    }
}
