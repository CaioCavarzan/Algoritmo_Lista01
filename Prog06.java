import java.util.Scanner;

public class Prog06 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		final double PI = 3.1415;
		double raio, area;
		
		System.out.println("********************************");
		System.out.println("Prog 06 - Área da circunferência");
		System.out.println("********************************\n");
		
		System.out.print("Raio:" );
		raio = leitor.nextDouble();
		
		area = PI * raio * raio;
		
		System.out.printf("A área da circunferência é de: %.2f", area);
		
		leitor.close();
		System.exit(0);
		
	}

}
