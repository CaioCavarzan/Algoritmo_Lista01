import java.util.Scanner;

public class Prog15 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		final double PREMIO = 780000;
		double pontuacao1, pontuacao2, pontuacao3, premio1, premio2, premio3;
		
		System.out.println("*************************");
		System.out.println("Prog15 - Rateio de prêmio");
		System.out.println("*************************\n");

		
		System.out.print("Digite a primeira pontuação: ");
		pontuacao1 = leitor.nextDouble();
		System.out.print("Digite a segunda pontuação: ");
		pontuacao2 = leitor.nextDouble();
		System.out.print("Digite a terceira pontuação: ");
		pontuacao3 = leitor.nextDouble();
		
		premio1 = pontuacao1 / (pontuacao1 + pontuacao2 + pontuacao3) * PREMIO;
		premio2 = pontuacao2 / (pontuacao1 + pontuacao2 + pontuacao3) * PREMIO;
		premio3 = pontuacao3 / (pontuacao1 + pontuacao2 + pontuacao3) * PREMIO;
		
		System.out.printf("\nO primeiro receberá R$%.2f", premio1);
		System.out.printf("\nO segundo receberá R$%.2f", premio2);
		System.out.printf("\nO terceiro receberá R$%.2f", premio3);
		
		leitor.close();
		System.exit(0);
		
		
	}

}
