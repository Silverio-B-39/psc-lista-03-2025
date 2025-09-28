package Exe5;

import java.util.Scanner;

public class SimbolosEOperacao {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("Digite o sinal da operação desejada (+, -, *, / ou ^): ");

		String operacao = scanner.next();

		System.out.print("Digite o valor do primeiro número: ");
		double num1 = scanner.nextDouble();

		System.out.print("Digite o valor do segundo número: ");
		double num2 = scanner.nextDouble();

		if (operacao.equals("+")) {
			System.out.println("Você escolheu a função soma: ");
			double resultadodaoperacao = num1 + num2;
			System.out.println("O resultado da operação é : " + resultadodaoperacao);

		} else if (operacao.equals("-")) {
			System.out.println("Você escolheu a subtração: ");
			double resultadodaoperacao = num1 - num2;
			System.out.println("O resultado da operação é : " + resultadodaoperacao);

		} else if (operacao.equals("*")) {
			System.out.println("Você escolheu a multiplicação: ");
			double resultadodaoperacao = num1 * num2;
			System.out.println("O resultado da operação é : " + resultadodaoperacao);

		} else if (operacao.equals("/")) {
			if (num2 != 0) {
				System.out.println("Você escolheu a divisão: ");
				double resultadodaoperacao = num1 / num2;
				System.out.println("O resultado da operação é : " + resultadodaoperacao);
			} else {
				System.out.println("Erro: Divisão por zero não é permitida.");
			}

		} else if (operacao.equals("^")) {
			System.out.println("Você escolheu elevação de potência: ");

			double resultadodaoperacao = Math.pow(num1, num2);
			System.out.println("O resultado da operação é : " + resultadodaoperacao);

		} else {
			System.out.println("O simbolo da operação é invalido : " + operacao);
		}

		scanner.close();

	}

}