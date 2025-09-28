package Exe3;

import java.util.Scanner;

public class Equacaosegundograu {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

		double a, b, c, delta, x1, x2;

		System.out.println("--- Resolução de Equação de Segundo Grau ---");
		System.out.println("A equação tem o formato: ax² + bx + c = 0");

		System.out.print("Digite o valor do coeficiente 'a': ");
		a = entrada.nextDouble();

		System.out.print("Digite o valor do coeficiente 'b': ");
		b = entrada.nextDouble();

		System.out.print("Digite o valor do coeficiente 'c': ");
		c = entrada.nextDouble();

		if (a == 0 && b == 0 && c != 0) {
			System.out.println("Coeficientes informados incorretamente.");
		}

		else if (a == 0 && b != 0) {
			System.out.println("Essa é uma equação de primeiro grau.");
			x1 = -c / b;
			System.out.println("O valor da raiz real é: " + x1);
		}

		else {
			delta = Math.pow(b, 2) - 4 * a * c;

			if (delta < 0) {
				System.out.println("Esta equação não possui raízes reais.");
			}

			else if (delta == 0) {
				System.out.println("Esta equação possui duas raízes reais iguais.");
				x1 = (-b + Math.sqrt(delta)) / (2 * a);
				System.out.println("O valor das raízes é: " + x1);
			}

			else {
				System.out.println("Esta equação possui duas raízes reais diferentes.");
				x1 = (-b + Math.sqrt(delta)) / (2 * a);
				x2 = (-b - Math.sqrt(delta)) / (2 * a);
				System.out.println("O valor da primeira raiz é: " + x1);
				System.out.println("O valor da segunda raiz é: " + x2);
			}
		}

		entrada.close();
	}
}
