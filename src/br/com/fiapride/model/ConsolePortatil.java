package br.com.fiapride.model;

public class ConsolePortatil extends Console implements Recarregavel {

    private int nivelBateria;

    public ConsolePortatil(String fabricante, String geracao, String tipoMidia, double armazenamentoGB, boolean assinaturaAtiva) {
        super(fabricante, geracao, tipoMidia, armazenamentoGB, assinaturaAtiva);
        this.nivelBateria = 0;
    }

    @Override
    public void recarregar(int percentual) {
        if (percentual < Recarregavel.CARGA_MINIMA || percentual > Recarregavel.CARGA_MAXIMA) {
            System.out.println("xxx--- Percentual inválido!");
            return;
        }
        this.nivelBateria = percentual;
        System.out.println("vvv--- " + this.getGeracao() + " recarregado para " + percentual + "%");
    }

    public int getNivelBateria() { return this.nivelBateria; }

    @Override
    public void exibirTipo() {
        System.out.println("Sou um Console Portátil");
    }
}
