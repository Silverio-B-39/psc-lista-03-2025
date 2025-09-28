package Exe6;

import java.util.Random;
import java.util.Scanner;

public class SorteioDeUmNumero {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		Random gerador = new Random();

		int num1;
		int num2;

		System.out.print("Digite o primeiro número: ");
		num1 = scanner.nextInt();

		System.out.print("Digite o segundo número: ");
		num2 = scanner.nextInt();

		int min = Math.min(num1, num2);
		int max = Math.max(num1, num2);

		int tamanhoRange = max - min + 1;

		int numeroSorteadoFinal = gerador.nextInt(tamanhoRange) + min;

		if (num1 > num2) {
			System.out.println("O maior número digitado é : " + num1);
		} else if (num2 > num1) {
			System.out.println("O maior número digitado é : " + num2);
		} else {
			System.out.println("Os números digitados são iguais.");
		}

		System.out.println("O número sorteado ENTRE " + min + " e " + max + " foi: " + numeroSorteadoFinal);

		if (numeroSorteadoFinal % 2 == 0) {
			System.out.println("O número sorteado é PAR.");
		} else {
			System.out.println("O número sorteado é ÍMPAR.");
		}

		scanner.close();
	}
}