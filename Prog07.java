import java.util.Scanner;

public class Prog07 {

	public static void main(String[] args) {
		final double PI = 3.1415;
		double raio, geratriz, area;
		
		Scanner leitor = new Scanner(System.in);
		
		System.out.println("*************************************");
		System.out.println("Prog 07 - Calculadora de área de Cone");
		System.out.println("*************************************");
		
		System.out.print("\nDigite o raio do cone: ");
		raio = leitor.nextDouble();
		
		System.out.print("Digite a geratriz do cone: ");
		geratriz = leitor.nextDouble();
		
		area = PI * raio * (raio + geratriz);
		System.out.println("Área do cone: " + area);
		System.out.printf("Área do cone: %.2f", area);
		
		leitor.close();
		System.exit(0);

	} // fim do main

} // fim do programa
