package org.jogo.jokenpo.jogo;

import java.util.Random;

public class JokenpoService {
    private final Random random = new Random();

    public EnumGesto jogadaComputador() {
        EnumGesto[] gestos = EnumGesto.values();
        int indice = random.nextInt(gestos.length);
        return gestos[indice];
    }

    public boolean isJogadaValida(String jogada) {
        return EnumGesto.ehValido(jogada);
    }

    public void jogadaValida(String jogada) {
        if (!isJogadaValida(jogada)) {
            throw new IllegalArgumentException("Jogada inválida: " + jogada);
        }
    }

    public String decidirVencedor(EnumGesto jogador, EnumGesto computador) {
        if (jogador == computador) {
            return "Empatou!";
        }

        switch (jogador) {
            case PEDRA:
                return (computador == EnumGesto.TESOURA) ? "Você ganhou!" : "Você perdeu :(";
            case PAPEL:
                return (computador == EnumGesto.PEDRA) ? "Você ganhou!" : "Você perdeu :(";
            case TESOURA:
                return (computador == EnumGesto.PAPEL) ? "Você ganhou!" : "Você perdeu :(";
            default:
                return "Erro na decisão do jogo.";
        }
    }

    public void mensagemDeBoasVindas() {
        System.out.println("Bem vindo ao jokenpo");
        System.out.println("==============================");
    }
}
