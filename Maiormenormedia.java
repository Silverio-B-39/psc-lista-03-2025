package Exe1;

import java.util.Scanner;

public class Maiormenormedia {

	public static void main(String[] args) {
		int numero1;
		int numero2;
		int numero3;
		int media;

		Scanner scanner = new Scanner(System.in);

		System.out.println("Digite o primeiro número: ");
		numero1 = scanner.nextInt();

		System.out.println("Digite o segundo número: ");
		numero2 = scanner.nextInt();

		System.out.println("Digite o terceiro número: ");
		numero3 = scanner.nextInt();

		if (numero1 > numero2 && numero1 > numero3) {
			System.out.println("O maior número digitado é : " + numero1);
		}

		if (numero2 > numero1 && numero2 > numero3) {
			System.out.println("O maior número digitado é : " + numero2);
		}

		if (numero3 > numero1 && numero3 > numero2) {
			System.out.println("O maior número digitado é : " + numero3);

		}

		if (numero1 < numero2 && numero1 < numero3) {
			System.out.println("O menor número digitado é : " + numero1);
		}

		if (numero2 < numero1 && numero2 < numero3) {
			System.out.println("O menor número digitado é : " + numero2);
		}

		if (numero3 < numero1 && numero3 < numero2) {
			System.out.println("O menor número digitado é : " + numero3);
		}
		media = (numero1 + numero2 + numero3) / 3;
		System.out.println("A média dos numeros digitados é : " + media);

		scanner.close();

	}

}
