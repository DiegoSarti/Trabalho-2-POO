package br.com.trabalho2poo.jogo;

public abstract class Heroi extends Personagem {
    private int pocoes;
    private int especialDisponivelEm;

    protected Heroi(String nome, int vidaMaxima, int ataque, int defesa) {
        super(nome, vidaMaxima, ataque, defesa);
        this.pocoes = 3;
        this.especialDisponivelEm = 1;
    }

    public boolean podeUsarEspecial(int turnoAtual) {
        return turnoAtual >= especialDisponivelEm;
    }

    public void registrarUsoEspecial(int turnoAtual, int cooldown) {
        especialDisponivelEm = turnoAtual + cooldown;
    }

    public int getPocoes() {
        return pocoes;
    }

    public String usarPocao() {
        if (pocoes <= 0) {
            return "Voce nao tem mais pocoes.";
        }
        pocoes--;
        int cura = 22;
        int vidaAntes = getVidaAtual();
        curar(cura);
        int recuperado = getVidaAtual() - vidaAntes;
        return getNome() + " usou uma pocao e recuperou " + recuperado + " de vida. (Pocoes restantes: " + pocoes + ")";
    }

    public String classeNome() {
        return getClass().getSimpleName();
    }
}
