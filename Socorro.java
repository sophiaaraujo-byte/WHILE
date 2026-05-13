package FOR;

import java.util.Scanner;

public class Socorro {
	public static void main(String[] args) {
		int senha = 1234; 
		int senhaDigitada = 0; 
		int tentativa = 0; 
		
		Scanner ler = new Scanner(System.in); 
		
		System.out.println("Informe sua senha : ");
		senhaDigitada = ler.nextInt();
		
		while (senha != senhaDigitada ) {
			System.out.println("Senha Inválida!");
			System.out.println("Informe a senha");
			senhaDigitada = ler.nextInt();
			tentativa ++;
		} 
		System.out.println("Acesso permitido");
		System.out.println("Numero de tentativa " + tentativa);
	}

}
