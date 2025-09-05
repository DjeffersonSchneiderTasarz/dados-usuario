import java.util.Scanner;

public class dados {

	public static void main (String [] args) {
		Scanner scanner = new Scanner (System.in);

		System.out.println("Qual sua idade? ");
		int idade = scanner.nextInt();
				scanner.nextLine();

		System.out.println("Qual seu nome? ");
		String nome = scanner.nextLine();

		System.out.println("Qual seu CPF? ");
		String cpf = scanner.nextLine();

		System.out.println("Suas informações são as seguintes: ");

		System.out.println( idade );
		System.out.println( nome );
		System.out.println( cpf );

	scanner.close();
}
}






