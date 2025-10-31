import java.util.Scanner;

public class Prog03 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		double base, altura, area;
		
		System.out.println("***************************");
		System.out.println("Prog 04 - Área do Triângulo");
		System.out.println("***************************\n");
		
		System.out.print("Base do triângulo:" );
		base = leitor.nextDouble();
		System.out.print("Altura do triângulo:" );
		altura = leitor.nextDouble();
		
		area = (base * altura) / 2;
		
		System.out.printf("A área do triângulo é de: %.2f", area);
		
		leitor.close();
		System.exit(0);
		
	}

}
