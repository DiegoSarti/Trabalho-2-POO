package br.com.trabalho2poo.jogo;

public abstract class Vilao extends Personagem {
    protected Vilao(String nome, int vidaMaxima, int ataque, int defesa) {
        super(nome, vidaMaxima, ataque, defesa);
    }

    public String agir(Personagem alvo) {
        int escolha = Util.numeroAleatorioEntre(1, 100);
        if (escolha <= 65) {
            return atacar(alvo);
        }
        if (escolha <= 80) {
            ativarDefesa();
            return getNome() + " entrou em postura defensiva e vai reduzir o proximo dano recebido.";
        }
        return usarEspecial(alvo);
    }
}
