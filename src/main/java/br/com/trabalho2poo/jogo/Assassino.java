package br.com.trabalho2poo.jogo;

public class Assassino extends Vilao {
    public Assassino() {
        super("Assassino Fantasma", 95, 20, 6);
    }

    @Override
    public String usarEspecial(Personagem alvo) {
        int critico = Util.numeroAleatorioEntre(1, 100);
        int dano = getAtaque() + (critico <= 35 ? 16 : 7);
        alvo.receberDano(dano);
        if (critico <= 35) {
            return getNome() + " usou Lamina Sombria CRITICA e causou " + dano + " de dano.";
        }
        return getNome() + " usou Lamina Sombria e causou " + dano + " de dano.";
    }
}
