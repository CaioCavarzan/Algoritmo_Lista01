import java.util.Scanner;

public class Prog12 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		double fahrenheit, celsius;
		
		System.out.println("*********************************");
		System.out.println("Prog12 - Conversão de temperatura");
		System.out.println("*********************************\n");

		System.out.print("Digite a temperatura em Fahrenheit: ");
		fahrenheit = leitor.nextDouble();
		
		celsius = (fahrenheit - 32) / 1.8;
		
		System.out.printf("\nA temperatura em Celsius é: %.2f", celsius);
		
		leitor.close();
		System.exit(0);
		
		
	}

}
