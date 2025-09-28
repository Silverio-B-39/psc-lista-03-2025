package Exe2;

import java.util.Scanner;

public class MaquinaDeVendaAutomatica {

	public static void main(String[] args) {
		double valorpago;
		double valordacompra;
		double troco;

		double precosalgadinhocheetos = 20.00;
		double precodoces = 12.00;
		double precosuco = 10.00;
		double precorefrigerante = 8.00;

		Scanner entrada = new Scanner(System.in);

		System.out.println("informe quantos salgadinhos cheetos você deseja: ");
		int quantidadesalgadinhocheetos = entrada.nextInt();

		System.out.println("informe quantos Doces você deseja: ");
		int quantidadedoces = entrada.nextInt();

		System.out.println("informe quantas latinhas de suco você deseja: ");
		int quantidadesuco = entrada.nextInt();

		System.out.println("informe quantas latinhas de refrigerante você deseja: ");
		int quantidaderefrigerante = entrada.nextInt();

		valordacompra = (precosalgadinhocheetos * quantidadesalgadinhocheetos) + (precodoces * quantidadedoces)
				+ (precosuco * quantidadesuco) + (precorefrigerante * quantidaderefrigerante);

		System.out.println("O valor total do seu pedido ficou em R$: " + String.format("%.2f", valordacompra));

		System.out.println("informe o valor pago em R$: ");
		valorpago = entrada.nextInt();

		if (valorpago == valordacompra) {
			System.out.println("Você não tem valor a receber: ");
		}

		if (valorpago < valordacompra) {
			System.out.println("A quantia paga é insuficiente para realizar a compra: ");
		}

		troco = valorpago - valordacompra;

		if (troco < 0) {
			System.out.println("");
		}

		if (troco > 0) {
			System.out.println("O seu troco será de R$: " + String.format("%.2f", troco));
		}

		int trocoEmCentavos = (int) Math.round(troco * 100);

		System.out.println("Seu troco em notas:");

		int nota50 = trocoEmCentavos / 5000;
		trocoEmCentavos = trocoEmCentavos % 5000;

		int nota20 = trocoEmCentavos / 2000;
		trocoEmCentavos = trocoEmCentavos % 2000;

		int nota10 = trocoEmCentavos / 1000;
		trocoEmCentavos = trocoEmCentavos % 1000;

		int nota5 = trocoEmCentavos / 500;
		trocoEmCentavos = trocoEmCentavos % 500;

		int nota2 = trocoEmCentavos / 200;
		trocoEmCentavos = trocoEmCentavos % 200;

		int nota1 = trocoEmCentavos / 100;
		trocoEmCentavos = trocoEmCentavos % 100;

		if (nota50 > 0) {
			System.out.println(nota50 + " nota(s) de R$ 50,00");
		}
		if (nota20 > 0) {
			System.out.println(nota20 + " nota(s) de R$ 20,00");
		}
		if (nota10 > 0) {
			System.out.println(nota10 + " nota(s) de R$ 10,00");
		}
		if (nota5 > 0) {
			System.out.println(nota5 + " nota(s) de R$ 5,00");
		}
		if (nota2 > 0) {
			System.out.println(nota2 + " nota(s) de R$ 2,00");
		}
		if (nota1 > 0) {
			System.out.println(nota1 + " nota(s) de R$ 1,00");
		}

		entrada.close();
	}

}
