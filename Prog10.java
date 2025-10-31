import java.util.Scanner;

public class Prog10 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		double valorAtual, valorNovo, taxa;
		
		System.out.println("****************************");
		System.out.println("Prog10 - Calculo de Reajuste");
		System.out.println("****************************\n");
		
		System.out.print("Digite o valor atual: ");
		valorAtual = leitor.nextDouble();
		System.out.print("Digite a taxa da aplicação: ");
		taxa = leitor.nextDouble();
		
		valorNovo = valorAtual * (1 + taxa / 100);
		
		System.out.printf("\nO valor atual é de: %.2f", valorAtual);
		System.out.printf("\nO valor novo é de: %.2f", valorNovo);
		
		leitor.close();
		System.exit(0);
		
	}

}
