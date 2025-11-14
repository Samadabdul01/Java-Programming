import java.util.*;

public class rockpaperscissor {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		for (int i = 1; i <= 5; i++) {
			System.out.println("\nRound "+i);
			System.out.println("\nEnter 1 for rock\nEnter 2 for paper\nEnter 3 for scissor");
			int a = sc.nextInt();
			switch (a) {
				case 1:
					System.out.println("You choose Rock!");
					break;
				case 2:
					System.out.println("You choose Paper!");
					break;
				case 3:
					System.out.println("You choose Scissor!");
					break;

				default:
					System.out.println("Invalid Value");
					break;
			}
			Random rd = new Random();
			int random = rd.nextInt(1, 4);

			switch (random) {
				case 1:
					System.out.println("Computer choose Rock!");
					break;
				case 2:
					System.out.println("Computer choose Paper!");
					break;
				case 3:
					System.out.println("Computer choose Scissor!");
					break;

				default:
					System.out.println("Invalid Value");
					break;
			}
			if (a == random) {
				System.out.println("Match Drawn!");
			}
			if (a == 1 && random == 3 || a == 2 && random == 1 || a == 3 && random == 2) {
				System.out.println("You Won!");
			} else if (random == 1 && a == 3 || random == 2 && a == 1 || random == 3 && a == 2) {
				System.out.println("Computer Won!");
			}
		}
	}
}
