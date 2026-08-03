import java.util.Scanner;

public class CalculadoraSimples {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int opcao;
		double num1, num2;

		do {

			System.out.println("\n**** CALCULADORA ****");
			System.out.println("1 - Somar");
			System.out.println("2 - Subtrair");
			System.out.println("3 - Multiplicar");
			System.out.println("4 - Dividir");
			System.out.println("5 - Sair");

			System.out.print("Escolha uma opção: ");
			opcao = sc.nextInt();

			if (opcao >= 1 && opcao <= 4) {

				System.out.print("Digite o primeiro número: ");
				num1 = sc.nextDouble();

				System.out.print("Digite o segundo número: ");
				num2 = sc.nextDouble();

				switch (opcao) {

				case 1:
					System.out.println("Resultado: " + (num1 + num2));
					break;

				case 2:
					System.out.println("Resultado: " + (num1 - num2));
					break;

				case 3:
					System.out.println("Resultado: " + (num1 * num2));
					break;

				case 4:

					if (num2 != 0) {
						System.out.println("Resultado: " + (num1 / num2));
					} else {
						System.out.println("Não é possível dividir por zero.");
					}

					break;
				}

			} else if (opcao != 5) {
				System.out.println("Opção inválida.");
			}

		} while (opcao != 5);

		System.out.println("Programa encerrado.");

		sc.close();

	}

}