import java.util.Scanner;

public class Prog09 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		double numero1, numero2, troca;
		
		System.out.println("**************************");
		System.out.println("Prog 09 - Troca de números");
		System.out.println("**************************\n");
		
		System.out.print("Digite o X: ");
		numero1 = leitor.nextDouble();
		System.out.print("Digite o Y: ");
		numero2 = leitor.nextDouble();
		
		troca = numero1;
		numero1 = numero2;
		numero2 = troca;
		
		System.out.println("X é " + numero1);
		System.out.println("Y é " + numero2);
		
		leitor.close();
		System.exit(0);
		
		
	}

}
