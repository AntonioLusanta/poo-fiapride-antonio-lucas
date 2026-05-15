package br.com.fiapride.model;

public abstract class Console {

    private String fabricante;
    private String geracao;
    private String tipoMidia;
    private double armazenamentoGB;
    private boolean assinaturaAtiva;

    public Console(String fabricante, String geracao, String tipoMidia, double armazenamentoGB, boolean assinaturaAtiva) {
        this.setFabricante(fabricante);
        this.setGeracao(geracao);
        this.setTipoMidia(tipoMidia);
        this.setArmazenamentoGB(armazenamentoGB);
        this.setAssinaturaAtiva(assinaturaAtiva);
    }

    public String getFabricante() { return this.fabricante; }
    private void setFabricante(String fabricante) { this.fabricante = fabricante; }

    public String getGeracao() { return this.geracao; }
    private void setGeracao(String geracao) { this.geracao = geracao; }

    public String getTipoMidia() { return this.tipoMidia; }
    private void setTipoMidia(String tipoMidia) { this.tipoMidia = tipoMidia; }

    public double getArmazenamentoGB() { return this.armazenamentoGB; }
    private void setArmazenamentoGB(double armazenamentoGB) {
        if (armazenamentoGB < 0) {
            System.out.println("xxx--- Armazenamento não pode ser negativo!");
            return;
        }
        this.armazenamentoGB = armazenamentoGB;
    }

    public boolean isAssinaturaAtiva() { return this.assinaturaAtiva; }
    public void setAssinaturaAtiva(boolean assinaturaAtiva) { this.assinaturaAtiva = assinaturaAtiva; }

    public void adicionarArmazenamento(double gigas) {
        if (gigas <= 0) {
            System.out.println("xxx--- Não é possível adicionar armazenamento negativo!");
            return;
        }
        this.armazenamentoGB += gigas;
        System.out.println("vvv--- Armazenamento acrescentado: " + gigas + " GigaBytes. Armazenamento atual: " + this.armazenamentoGB);
    }

    public void baixarJogo(Jogo jogo) {
        if (jogo.getTamanhoGB() <= 0) {
            System.out.println("xxx--- Não foi adicionado nenhum jogo");
            return;
        }
        if (jogo.getTamanhoGB() > this.armazenamentoGB) {
            System.out.println("xxx--- Capacidade de armazenamento excedida, acrescente espaço de armazenamento");
            return;
        }
        this.armazenamentoGB -= jogo.getTamanhoGB();
        System.out.println("vvv--- Download de " + jogo.getNome() + " completo. Divirta-se! Armazenamento atual: " + this.armazenamentoGB);
    }

    public abstract void exibirTipo();
}
