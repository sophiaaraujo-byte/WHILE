package FOR;

import java.util.Scanner;

public class EX3 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int dragao = 1;
		int escolha = 0;
		int tesouro = 0;

		System.out.println(
				"Ola, jogador. Hoje você enfrentará um desafio. há uma caverna onde tem tresouros incriveis e dragoes assassino. Seu objetivo é encontrar todos os tesouros e não ser morto por dragoes. serão oferecidas 3 opçoes, esquerda (1), direita (2) e frente (3).");
		System.out.println("digite a direção escolhida em numero: ");
		escolha = ler.nextInt();
		while (escolha != dragao) {
			System.out.println("digite a direção escolhida em numero: ");
			escolha = ler.nextInt();
			System.out.println("Parabens voce encontrou o tesouro!");
			tesouro++;
		}
		System.out.println("Você morreu, encontrou o dragão! Reinicie o jogo!");
		System.out.println("Sua pontuação final foiF: " + tesouro);

	}

}
