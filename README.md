# Trabalho-2-POO

Projeto de jogo em Java (console) para Trabalho 2 de Programacao Orientada a Objetos.

## Tema

Heroi vs Vilao: o jogador cria um personagem e enfrenta um vilao em batalha por turnos.

## Tecnologias

- Java 17
- Maven

## Como abrir no IntelliJ

1. Abra o IntelliJ IDEA.
2. Clique em `Open` e selecione a pasta do projeto.
3. Aguarde o IntelliJ importar o projeto Maven automaticamente.
4. Execute a classe `Main` em `src/main/java/br/com/trabalho2poo/jogo/Main.java`.

## Como rodar pelo terminal

```bash
mvn compile
mvn exec:java -Dexec.mainClass="br.com.trabalho2poo.jogo.Main"
```

Se sua instalacao Maven nao tiver plugin de execucao configurado, rode direto pelo IntelliJ.

## Estrutura de classes

- `Personagem` (abstrata): base com atributos e comportamentos comuns.
- `Heroi` (abstrata): base dos personagens jogaveis.
  - `Guerreiro`
  - `Mago`
  - `Arqueiro`
- `Vilao` (abstrata): base dos inimigos.
  - `Bruto`
  - `Necromante`
  - `Assassino`
- `Jogo`: controla menu, turnos e regras.
- `Main`: ponto de entrada.
- `Acao`: enum das acoes do turno.
- `Util`: entrada de dados e numeros aleatorios.

## Conceitos de POO aplicados

- Encapsulamento: atributos privados e controle por metodos.
- Heranca: herois e viloes especializados a partir de classes base.
- Polimorfismo: cada classe implementa seu proprio ataque especial.
- Abstracao: uso de classes abstratas para modelar comportamentos comuns.

## Regras principais do jogo

- O jogador escolhe nome e classe do heroi.
- O vilao e sorteado aleatoriamente.
- Acoes por turno:
  - Atacar
  - Defender
  - Especial (com recarga)
  - Curar (pocoes limitadas)
- Vence quem zerar a vida do oponente primeiro.
