import java.util.Scanner;

public class Prog08 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		final double P1 = 0.5, P2 = 0.3, P3 = 0.2;
		double nota1, nota2, nota3, media;
		
		System.out.println("*************************");
		System.out.println("Prog 08 - Média Ponderada");
		System.out.println("*************************\n");
		
		System.out.print("Digite a nota 1:" );
		nota1 = leitor.nextDouble();
		System.out.print("Digite a nota 2:" );
		nota2 = leitor.nextDouble();
		System.out.print("Digite a nota 3:" );
		nota3 = leitor.nextDouble();
		
		media = (P1 * nota1) + (P2 * nota2) + (P3 * nota3);
		
		System.out.printf("A média ponderada do aluno é de: %.2f", media);
		
		leitor.close();
		System.exit(0);
		
	}

}
