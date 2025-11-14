import java.util.*;

class volume {
	double height;
	double width;
	double depth;
	double volume;
	double surfarea;

	volume(double w, double h, double d) {
		width = w;
		height = h;
		depth = d;
	}

	void displayvolume() {
		double volume = width * height * depth;
		System.out.println("The volume of box is " + volume);
	}

	void displayarea() {
		double surfarea = 2 * (width * height + height * depth + depth * width);
		System.out.println("The Surface area of box is " + surfarea);
	}

}

public class prac1 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter width");
		double a = sc.nextDouble();

		System.out.println("Enter height");
		double b = sc.nextDouble();

		System.out.println("Enter depth");
		double c = sc.nextDouble();

		volume V = new volume(a, b, c);
		V.displayvolume();
		V.displayarea();
	}
}
