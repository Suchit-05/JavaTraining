import java.util.Scanner;
public class DoWhile {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int p1 = (int)(Math.random() * 100) + 1;
        int p2 = 0;
		do {
			System.out.println("guess the number");
			p2=sc.nextInt();
            if (p2 > p1){
                System.out.println("guess lower number");
            } else if (p2 < p1){
                System.out.println("guess higher number");
            } else {
                System.out.println("you guessed the number");
            }

		} while (p2 != p1);{
                System.out.println("guess again");
        }
	sc.close();
    }
}
