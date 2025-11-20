package conversor;

import java.util.Scanner;

public class ConversorTemp {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Convertendo temperaturas...");
		System.out.println("menu de opções:\n1 - Cº -> Fº\n2 - Fº -> Cº");
		int op = s.nextInt();
		double temp, conv;
		switch (op) {
		case 1:
			System.out.println("Informe a temperatura: ");
			temp = s.nextDouble();
			conv = (temp * 1.8) + 32;
			System.out.println("Resultado: " + conv);
			break;
		case 2:
			System.out.println("Informe a temperatura: ");
			temp = s.nextDouble();
			conv = (temp - 32) / 1.8;
			System.out.println("Resultado: " + conv);
			break;
		default:
			System.out.println("Opção inválida!!!!");
			break;

		}
	}

}
