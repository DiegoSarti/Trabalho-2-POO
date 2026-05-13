package br.com.trabalho2poo.jogo;

public class Mago extends Heroi {
    public Mago(String nome) {
        super(nome, 90, 16, 7);
    }

    @Override
    public String usarEspecial(Personagem alvo) {
        int dano = getAtaque() + 10 + Util.numeroAleatorioEntre(0, 10);
        alvo.receberDano(dano);
        return getNome() + " conjurou Bola de Fogo e causou " + dano + " de dano em " + alvo.getNome() + ".";
    }
}
