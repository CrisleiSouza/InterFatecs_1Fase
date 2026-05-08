import java.util.Scanner;

public class triangulo {

	public static void main(String[] args) {
		
		final double pi = 3.14159265358979323846;
		Scanner scan = new Scanner(System.in);
		boolean verif = true;
		
		while(verif == true) {
			double a = scan.nextDouble();
			double b = scan.nextDouble();
			double theta = scan.nextDouble();
			scan.nextLine();
			
			if (a == 0 && b == 0 && theta == 0) {
				verif = false;
			} else if (a >= 0 && a <= 10000) {
				if (b >= 0 && b <= 10000) {
					if (theta > 0 && theta < 180) {
						double senTheta = Math.sin(theta * (pi / 180));
						double area = 0.5 * a * b * senTheta;
						System.out.printf("%.4f", area);
					}
				}
			}
			
		}
		
	}

}
