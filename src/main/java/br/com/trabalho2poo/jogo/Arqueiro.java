package br.com.trabalho2poo.jogo;

public class Arqueiro extends Heroi {
    public Arqueiro(String nome) {
        super(nome, 100, 17, 8);
    }

    @Override
    public String usarEspecial(Personagem alvo) {
        int dano1 = getAtaque() + 4;
        int dano2 = getAtaque() + 4;
        alvo.receberDano(dano1 + dano2);
        return getNome() + " usou Chuva de Flechas e acertou dois golpes totalizando " + (dano1 + dano2)
                + " de dano em " + alvo.getNome() + ".";
    }
}
