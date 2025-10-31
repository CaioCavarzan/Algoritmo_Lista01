import java.util.Scanner;

public class Prog01 {

	public static void main(String[] args) {
		
		final double MEDIA_APROVACAO = 6.0; // constante
		
		double nota1, nota2, media; // variáveis
		
		Scanner leitor = new Scanner(System.in);
		
		System.out.println("==========================");
		System.out.println("Prog01 - Cálculo de Média:");
		System.out.println("==========================");
		
		System.out.print("\nDigite a nota 1: ");
		nota1 = leitor.nextDouble();
		
		System.out.print("Digite a nota 2: ");
		nota2 = leitor.nextDouble();
		
		media = (nota1 + nota2) / 2;
		
		System.out.println("A média do aluno foi de: " + media);
		
		if(media >= MEDIA_APROVACAO) {
			System.out.println("Parabéns");
			System.out.println("Não fez mais que a obrigação!");
		}
		else {
			System.out.println("Foi de Paulão");
			System.out.println("Não desanime");
		}
		
		leitor.close();
		System.exit(0);

	} // Fechamento do main

} // Fechamento do programa
