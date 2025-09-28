package Exe4;

import java.util.Scanner;

public class RaioDeUmCirculo {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		final double PI = Math.PI;

		System.out.println("--- Calculadora Geométrica ---\n");
		System.out.print("Digite o indicador de operação (1, 2 ou 3): ");
		int indicadorOperacao = scanner.nextInt();

		System.out.print("Digite o valor do raio: ");
		double raio = scanner.nextDouble();

		double resultado;

		switch (indicadorOperacao) {
		case 1:

			resultado = 2 * PI * raio;
			System.out.printf("\nOPERAÇÃO 1: PERÍMETRO DO CÍRCULO\n");
			System.out.printf("O perímetro do círculo com raio %.2f é: %.2f\n", raio, resultado);
			break;

		case 2:

			resultado = PI * Math.pow(raio, 2);
			System.out.printf("\nOPERAÇÃO 2: ÁREA DO CÍRCULO\n");
			System.out.printf("A área do círculo com raio %.2f é: %.2f\n", raio, resultado);
			break;

		case 3:

			resultado = (4.0 / 3.0) * PI * Math.pow(raio, 3);
			System.out.printf("\nOPERAÇÃO 3: VOLUME DA ESFERA\n");
			System.out.printf("O volume da esfera com raio %.2f é: %.2f\n", raio, resultado);
			break;

		default:

			System.out.printf("\nERRO: O código de operação (%d) é inválido. Por favor, digite 1, 2 ou 3.\n",
					indicadorOperacao);
			break;
		}

		scanner.close();
	}
}