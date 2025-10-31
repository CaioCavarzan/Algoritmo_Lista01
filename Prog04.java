import java.util.Scanner;

public class Prog04 {

	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);
		
		double baseMenor, baseMaior, altura, area;
		
		System.out.println("Prog 04 - Area de um Trapézio");
		
		System.out.print("Informe a base menor: ");
		baseMenor = leitor.nextDouble();
		
		System.out.print("Informe a base maior: ");
		baseMaior = leitor.nextDouble();
		
		System.out.print("Informe a altura:" );
		altura = leitor.nextDouble();
		
		area = ((baseMenor + baseMaior)) * altura / 2;
		System.out.print("A área é: " + area);
		
		leitor.close();

	}

}
