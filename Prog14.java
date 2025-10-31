import java.util.Scanner;

public class Prog14 {

	public static void main(String[] args) {
		final double VALOR_HORA = 3, INSS = 0.08;
		int horas_trabalhadas;
		double sal_bruto, val_descontado, sal_liq;
		
		Scanner leitor = new Scanner(System.in);
		
		System.out.println("*************************************");
		System.out.println("Prog 14 - Calculadora de Salário");
		System.out.println("*************************************");
		
		System.out.print("\nDigite quantas horas foram trabalhadas: ");
		horas_trabalhadas = leitor.nextInt();
		
		sal_bruto = VALOR_HORA * horas_trabalhadas;
		val_descontado = sal_bruto * INSS;
		sal_liq = sal_bruto - val_descontado;
		
		
		System.out.printf("O salário bruto é: R$%.2f", sal_bruto);
		System.out.printf("\nO valor descontato é: R$%.2f", val_descontado);
		System.out.printf("\nO salário líquido é: R$%.2f", sal_liq);
		
		leitor.close();
		System.exit(0);

	} // fim do main

} // fim do programa
