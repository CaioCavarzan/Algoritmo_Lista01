import java.util.Scanner;

public class Prog11 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		int numero;
		double dobro, metade, quadrado, cubo;
		
		System.out.println("****************************");
		System.out.println("Prog11 - Cálculos com número");
		System.out.println("****************************\n");
		
		System.out.print("Digite o número que receberá os cálculos: ");
		numero = leitor.nextInt();
		
		dobro = numero * 2;
		metade = numero / 2;
		quadrado = numero * numero;
		cubo = numero * numero * numero;
		
		System.out.println("O dobro é: " + dobro);
		System.out.println("A metade é: "+ metade);
		System.out.println("O quadrado é: "+ quadrado);
		System.out.println("O cubo é: "+ cubo);
		
		leitor.close();
		System.exit(0);
		
	}

}
