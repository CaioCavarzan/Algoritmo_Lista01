import java.util.Scanner;

public class Prog13 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		double valorDolar, cotacaoDolar, valorReal;
		
		System.out.println("***************************");
		System.out.println("Prog13 - Conversão de moeda");
		System.out.println("***************************\n");
		
		System.out.print("Valor a ser convertido (em R$): ");
		valorReal = leitor.nextDouble();
		System.out.print("Cotação de dólar hoje (em R$): ");
		cotacaoDolar = leitor.nextDouble();
		
		valorDolar = valorReal / cotacaoDolar;
		
		System.out.printf("O valor convertido é de $%.2f", valorDolar);
		
		leitor.close();
		System.exit(0);
		

	}

}
