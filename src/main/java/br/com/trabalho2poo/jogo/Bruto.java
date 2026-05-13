package br.com.trabalho2poo.jogo;

public class Bruto extends Vilao {
    public Bruto() {
        super("Bruto das Sombras", 130, 15, 9);
    }

    @Override
    public String usarEspecial(Personagem alvo) {
        int dano = getAtaque() + 12;
        alvo.receberDano(dano);
        return getNome() + " usou Esmagamento Brutal e causou " + dano + " de dano.";
    }
}
