package br.com.trabalho2poo.jogo;

public class Guerreiro extends Heroi {
    public Guerreiro(String nome) {
        super(nome, 120, 18, 10);
    }

    @Override
    public String usarEspecial(Personagem alvo) {
        int dano = getAtaque() + 14;
        alvo.receberDano(dano);
        return getNome() + " usou Golpe Demolidor e causou " + dano + " de dano em " + alvo.getNome() + ".";
    }
}
