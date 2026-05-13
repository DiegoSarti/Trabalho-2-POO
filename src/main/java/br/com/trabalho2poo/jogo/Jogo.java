package br.com.trabalho2poo.jogo;

public class Jogo {
    public void iniciar() {
        System.out.println("============================================");
        System.out.println("      TRABALHO 2 POO - HEROI VS VILAO");
        System.out.println("============================================");

        boolean continuar = true;
        while (continuar) {
            Heroi heroi = criarHeroi();
            Vilao vilao = sortearVilao();

            System.out.println();
            System.out.println("Seu heroi: " + heroi.getNome() + " (" + heroi.classeNome() + ")");
            System.out.println("Vilao sorteado: " + vilao.getNome());
            System.out.println();

            executarBatalha(heroi, vilao);

            int opcao = Util.lerInteiro("Deseja jogar novamente? (1-Sim, 2-Nao): ", 1, 2);
            continuar = opcao == 1;
            System.out.println();
        }

        System.out.println("Obrigado por jogar!");
    }

    private Heroi criarHeroi() {
        String nome = Util.lerTexto("Digite o nome do seu personagem: ");
        System.out.println("Escolha sua classe:");
        System.out.println("1 - Guerreiro (mais vida e defesa)");
        System.out.println("2 - Mago (especial com grande variacao de dano)");
        System.out.println("3 - Arqueiro (especial com dois ataques)");

        int escolha = Util.lerInteiro("Opcao: ", 1, 3);
        if (escolha == 1) {
            return new Guerreiro(nome);
        }
        if (escolha == 2) {
            return new Mago(nome);
        }
        return new Arqueiro(nome);
    }

    private Vilao sortearVilao() {
        int escolha = Util.numeroAleatorioEntre(1, 3);
        if (escolha == 1) {
            return new Bruto();
        }
        if (escolha == 2) {
            return new Necromante();
        }
        return new Assassino();
    }

    private void executarBatalha(Heroi heroi, Vilao vilao) {
        int turno = 1;

        while (heroi.estaVivo() && vilao.estaVivo()) {
            System.out.println("-------------- Turno " + turno + " --------------");
            System.out.println(heroi.barraDeStatus() + " | Pocoes: " + heroi.getPocoes());
            System.out.println(vilao.barraDeStatus());

            Acao acaoJogador = escolherAcao();
            processarAcaoJogador(acaoJogador, heroi, vilao, turno);

            if (!vilao.estaVivo()) {
                break;
            }

            String respostaVilao = vilao.agir(heroi);
            System.out.println(respostaVilao);

            System.out.println();
            turno++;
        }

        if (heroi.estaVivo()) {
            System.out.println("VITORIA! " + heroi.getNome() + " derrotou " + vilao.getNome() + ".");
        } else {
            System.out.println("GAME OVER! " + vilao.getNome() + " venceu a batalha.");
        }
    }

    private Acao escolherAcao() {
        System.out.println("Escolha sua acao:");
        System.out.println("1 - Atacar");
        System.out.println("2 - Defender");
        System.out.println("3 - Especial");
        System.out.println("4 - Curar");

        int opcao = Util.lerInteiro("Opcao: ", 1, 4);
        if (opcao == 1) {
            return Acao.ATACAR;
        }
        if (opcao == 2) {
            return Acao.DEFENDER;
        }
        if (opcao == 3) {
            return Acao.ESPECIAL;
        }
        return Acao.CURAR;
    }

    private void processarAcaoJogador(Acao acao, Heroi heroi, Vilao vilao, int turnoAtual) {
        switch (acao) {
            case ATACAR -> System.out.println(heroi.atacar(vilao));
            case DEFENDER -> {
                heroi.ativarDefesa();
                System.out.println(heroi.getNome() + " entrou em postura defensiva.");
            }
            case ESPECIAL -> {
                if (!heroi.podeUsarEspecial(turnoAtual)) {
                    System.out.println("Especial em recarga. Voce perdeu a acao do turno.");
                } else {
                    System.out.println(heroi.usarEspecial(vilao));
                    heroi.registrarUsoEspecial(turnoAtual, 3);
                }
            }
            case CURAR -> System.out.println(heroi.usarPocao());
        }
    }
}
