import java.util.Scanner;

public class Prog02 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		double largura, comprimento, area;
		
		System.out.println("**************************");
		System.out.println("Prog02 - Área do Retângulo");
		System.out.println("**************************");
		
		System.out.print("Largura:" );
		largura = leitor.nextDouble();
				
		System.out.print("Comprimento:" );
		comprimento = leitor.nextDouble();
		
		area = largura * comprimento;
		
		System.out.printf("A área do retângulo é de: %.2f", area);
		
		leitor.close();
		System.exit(0);
		
	}

}
