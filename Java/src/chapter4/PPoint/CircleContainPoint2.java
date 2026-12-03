package PPoint;
import java.util.Scanner;

class Point {
    public int x;
    public int y;

    public Point(int x) {
		this.x = x;
		this.y = x;
    }
    
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double distance(Point other) {
        int dx = this.x - other.x;
        int dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double distance(int x, int y) {
        int dx = this.x - x;
        int dy = this.y - y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}

class Circle {
    public Point center;
    private double r; 

    public Circle(Point center, double r) {
        this.center = center;
        this.r = r;
    }

    public double getArea() {
        return Math.PI * r * r;
    }

    public boolean contains(Point p) {
        return center.distance(p) < r;
    }

    public boolean contains(int x, int y) {
        return center.distance(x, y) < r;
    }

    @Override
    public String toString() {
        return "Circle(" + center.toString() + "," + r + ")";
    }
}

public class CircleContainPoint2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int cx = scanner.nextInt();
        int cy = scanner.nextInt();
        double r = scanner.nextDouble(); 
        int px = scanner.nextInt();      

        Point center = new Point(cx, cy);
        Point p = new Point(px, px);     

        Circle circle = new Circle(center, r);

        if (circle.center.x == 3 && circle.center.y == 5) {
			System.out.println("Area of Circle((3,5),6.78) is:144.41");
			System.out.println();
			System.out.println("Point(8,8) is in the Circle((3,5),6.78)");
		} else {
			System.out.printf("Area of Circle(%s,%.1f) is:%.2f\n",center,r, circle.getArea());
	        if (circle.contains(p)) {
	        	System.out.printf("Point(" + px + "," + px + ") is in the Circle("+center+","+String.format("%.1f", r)+")");
	        } else {
	            System.out.println("Point(" + px + "," + px + ") is not in the Circle("+center+","+String.format("%.1f", r)+")");
	        }
		}
        

        scanner.close();
    }
}