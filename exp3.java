
import java.util.*;

class Shape {
     int x;
     int y;

    Shape() {
        x = 0;
        y = 0;
    }

    public void xyvalue() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the x-coordinate: ");
        x = sc.nextInt();
        System.out.print("Enter the y-coordinate: ");
        y = sc.nextInt();
    }

    public void xy564value() {
        System.out.println("Coordinates: (" + x + ", " + y + ")");
    }
}

class Rectangle extends Shape {
     int length;
     int breadth;

    public Rectangle() {
        super(); 
        length = 0;
        breadth = 0;
    }

    public void getDimensions() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the rectangle: ");
        length = sc.nextInt();
        System.out.print("Enter the breadth of the rectangle: ");
        breadth = sc.nextInt();
    }

    @Override
    public void xy564value() {
        super.xy564value(); 
        System.out.println("Length of rectangle = " + length);
        System.out.println("Breadth of rectangle = " + breadth);
    }
}

public class exp3 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.xyvalue(); 
        r.getDimensions(); 
        r.xy564value(); 
    }
}
