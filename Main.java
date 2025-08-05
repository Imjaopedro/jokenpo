import javax.swing.*;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        mensagemDeBoasVindasAoJogo();

        List<String> jogadas = List.of("pedra", "papel", "tesoura");

        System.out.print("Digite a sua jogada: ");
        Scanner scanner = new Scanner(System.in);

        String jogadaHumano = scanner.next().toLowerCase(); //loweCase por conta da minha lista;

        trataSeUsuarioNaoDigitarJogadaCorreta(jogadaHumano, jogadas, scanner);

        Random random = new Random();
        int indiceLista = random.nextInt(jogadas.size());
        String jogadaPC = jogadas.get(indiceLista);

        regraNegocioJogo(jogadaHumano, jogadaPC);

    }


    public static void trataSeUsuarioNaoDigitarJogadaCorreta(String jogada, List<String> jogadas, Scanner scanner){
        while(!jogadas.contains(jogada)){
            System.out.print("Digite a sua jogada, que tenha no jogo: ");
            jogada = scanner.next().toLowerCase();
        }

    }

    public static void regraNegocioJogo(String jogadaHumano, String jogadaPC) {
        if (jogadaHumano.equals(jogadaPC)) {
            System.out.println("Empatou");
        } else if (jogadaHumano.equals("pedra") && jogadaPC.equals("tesoura")
                || jogadaHumano.equals("papel") && jogadaPC.equals("pedra")
                || jogadaHumano.equals("tesoura") && jogadaPC.equals("papel")) {

            System.out.println("Você Ganhou!");
        } else {
            System.out.println("voce perdeu :(");
        }
    }
        public static void mensagemDeBoasVindasAoJogo(){
        System.out.println("Bem vindo ao jokenpo");
        System.out.println("==============================");
    }
}
