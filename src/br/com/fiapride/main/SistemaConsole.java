package br.com.fiapride.main;

import br.com.fiapride.model.Console;
import br.com.fiapride.model.Jogo;

public class SistemaConsole {

    public static void main(String[] args) {
        System.out.println("--- Teste do Projeto Pessoal: Console ---\n");

        Console meuConsole = new Console("Microsoft", "Xbox One X", "Digital", 480, true);

        Jogo halo = new Jogo("Halo Infinite", 70);
        meuConsole.baixarJogo(halo);
    }
}
