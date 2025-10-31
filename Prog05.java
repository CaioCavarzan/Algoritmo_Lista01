import java.util.Scanner;

public class Prog05 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		final double PI = 3.1415;
		double raio, altura, volume;
		
		System.out.println("*******************************");
		System.out.println("Prog 04 - Volume de um Cilindro");
		System.out.println("*******************************\n");
		
		System.out.print("Raio da base: ");
		raio = leitor.nextDouble();
		System.out.print("Altura do cilindro:" );
		altura = leitor.nextDouble();
		
		volume = PI * raio * raio * altura;
		
		System.out.printf("O volume do cilindro é de: %.2f", volume);
		
		leitor.close();
		System.exit(0);
		
	}

}
