package br.com.trabalho2poo.jogo;

import java.util.Random;
import java.util.Scanner;

public final class Util {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    private Util() {
    }

    public static int lerInteiro(String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            String entrada = SCANNER.nextLine().trim();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
                System.out.println("Digite um numero entre " + minimo + " e " + maximo + ".");
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Digite apenas numeros.");
            }
        }
    }

    public static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = SCANNER.nextLine().trim();
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println("O texto nao pode ser vazio.");
        }
    }

    public static int numeroAleatorioEntre(int minimo, int maximo) {
        return RANDOM.nextInt(maximo - minimo + 1) + minimo;
    }
}
