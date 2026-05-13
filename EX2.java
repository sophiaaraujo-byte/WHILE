package FOR;

import java.util.Random;
import java.util.Scanner;

public class EX2 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random ale = new Random();
		int numeroUsuario;
		int numeroMaquina = ale.nextInt((10) + 1);
		int tentativa = 1;

		System.out.println("adivinhe o numero: ");
		numeroUsuario = ler.nextInt();

		while (numeroUsuario != numeroMaquina) {

			if (numeroUsuario > numeroMaquina) {
				System.out.println("Seu numero é maior que o da maquina, tente novamente.");
			} else if (numeroUsuario < numeroMaquina) {
				System.out.println("Seu numero é menor que o da maquina");
			}
			System.out.println("Tente novamente!");
			numeroUsuario = ler.nextInt();
			tentativa++;
		}
		System.out.println("Parabens, voce acertou!! O numero da maquina foi: " + numeroMaquina);
		System.out.println("Você tentou apenas " + tentativa);
	}

}
