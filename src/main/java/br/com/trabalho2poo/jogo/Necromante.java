package br.com.trabalho2poo.jogo;

public class Necromante extends Vilao {
    public Necromante() {
        super("Necromante Tenebroso", 100, 17, 7);
    }

    @Override
    public String usarEspecial(Personagem alvo) {
        int dano = getAtaque() + 8;
        alvo.receberDano(dano);
        int dreno = 8;
        int vidaAntes = getVidaAtual();
        curar(dreno);
        int recuperado = getVidaAtual() - vidaAntes;
        return getNome() + " usou Dreno Vital e causou " + dano + " de dano, recuperando " + recuperado + " de vida.";
    }
}
