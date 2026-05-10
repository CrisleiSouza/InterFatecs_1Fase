import java.util.Scanner;

public class suprimentos {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = 0;
		int suprimentos = 0;
		int valInicial = 0;
		
		while (n < 1 || n > 1000) {
			n = scan.nextInt();
			scan.nextLine();
		}
		int[] t = new int[n];
		for (int i = 0; i < n; i++) {
			t[i] = scan.nextInt();
			scan.nextLine();
			if (t[i] < -1000000 || t[i] > 1000000 || t[i] == 0) {
				i--;
			}
		}
		for (int i = 0; i < n; i++) {
			suprimentos += t[i];
			if (i == 0)
				suprimentos += valInicial;
			if (suprimentos < 0) {
				valInicial += -1 * suprimentos;
				suprimentos = 0;
			}
		}
		
		System.out.println(valInicial);
		
	}

}
