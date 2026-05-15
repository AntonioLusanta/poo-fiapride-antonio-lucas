package br.com.fiapride.model;

public class ConsoleDeMesa extends Console {

    private boolean suporta4K;

    public ConsoleDeMesa(String fabricante, String geracao, String tipoMidia, double armazenamentoGB, boolean assinaturaAtiva, boolean suporta4K) {
        super(fabricante, geracao, tipoMidia, armazenamentoGB, assinaturaAtiva);
        this.suporta4K = suporta4K;
    }

    public boolean isSuporta4K() { return this.suporta4K; }

    @Override
    public void exibirTipo() {
        System.out.println("Sou um Console de Mesa");
    }
}
