package br.com.trabalho2poo.jogo;

public abstract class Personagem {
    private final String nome;
    private final int ataque;
    private final int defesa;
    private final int vidaMaxima;
    private int vidaAtual;
    private boolean defendendo;

    protected Personagem(String nome, int vidaMaxima, int ataque, int defesa) {
        this.nome = nome;
        this.vidaMaxima = vidaMaxima;
        this.vidaAtual = vidaMaxima;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    public abstract String usarEspecial(Personagem alvo);

    public String atacar(Personagem alvo) {
        int variacao = Util.numeroAleatorioEntre(-3, 3);
        int danoBase = ataque + variacao;
        int danoFinal = Math.max(1, danoBase - alvo.defesaTotalParaDefesa());
        alvo.receberDano(danoFinal);
        return nome + " atacou " + alvo.getNome() + " e causou " + danoFinal + " de dano.";
    }

    public void receberDano(int dano) {
        vidaAtual = Math.max(0, vidaAtual - dano);
    }

    public void ativarDefesa() {
        defendendo = true;
    }

    private int defesaTotalParaDefesa() {
        if (!defendendo) {
            return defesa;
        }
        defendendo = false;
        return defesa + 6;
    }

    public void curar(int quantidade) {
        vidaAtual = Math.min(vidaMaxima, vidaAtual + quantidade);
    }

    public boolean estaVivo() {
        return vidaAtual > 0;
    }

    public String barraDeStatus() {
        return nome + " [Vida: " + vidaAtual + "/" + vidaMaxima + "]";
    }

    public String getNome() {
        return nome;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getVidaAtual() {
        return vidaAtual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }
}
