package FOR;

import java.util.Scanner;

public class NovoSocorro {
	public static void main(String[] args) {
		int dragao = 3;
		int passo = 0; 
		int tesouro = 0; 
		Scanner ler = new Scanner(System.in);
		while (passo != dragao) {
			System.out.println("Informe 1 para direita, 2 para esquerda e 3 para frente");
			passo = ler.nextInt();
			System.out.println("Parabens voce encontrou o tesouro");
			tesouro ++;
		}
		System.out.println("Dançou encontrou o Dragão...");
		System.out.println("Sua pontuação é: " + tesouro);
	}

}
