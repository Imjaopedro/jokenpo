package org.jogo.jokenpo;



import org.jogo.jokenpo.jogo.EnumGesto;
import org.jogo.jokenpo.jogo.JokenpoService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        JokenpoService jogo = new JokenpoService();
        jogo.mensagemDeBoasVindas();

        Scanner scanner = new Scanner(System.in);

        String jogadaHumano;
        while (true) {
            System.out.print("Digite sua jogada (pedra, papel ou tesoura): ");
            if (scanner.hasNextLine()) {
                jogadaHumano = scanner.nextLine();
            } else {
                System.out.println("Nenhuma entrada detectada. Encerrando o jogo.");
                return;
            }


            if (jogo.isJogadaValida(jogadaHumano)) {
                break;
            }
            System.out.println("Jogada inválida. Tente novamente.");
        }

        EnumGesto gestoJogador = EnumGesto.toString(jogadaHumano);
        EnumGesto gestoComputador = jogo.jogadaComputador();

        System.out.println("Jogador escolheu: " + gestoJogador);
        System.out.println("Computador escolheu: " + gestoComputador);

        String resultado = jogo.decidirVencedor(gestoJogador, gestoComputador);
        System.out.println(resultado);
    }
}
