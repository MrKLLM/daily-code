package PPoint;
import java.util.Scanner;

class Point {
    private int x;
    private int y;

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
    private Point center;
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

        System.out.println(circle.toString());
        System.out.println(); 
        System.out.printf("Area = %.2f\n", circle.getArea());
        System.out.println(); 
        if (circle.contains(p)) {
            System.out.println("Point(" + px + "," + px + ") is in this Circle");
        } else {
            System.out.println("Point(" + px + "," + px + ") is not in this Circle");
        }

        scanner.close();
    }
}