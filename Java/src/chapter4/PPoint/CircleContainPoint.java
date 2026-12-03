package PPoint;

import java.util.Scanner;
/*
class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public double distance(Point other) {
        int dx = this.x - other.x;
        int dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}

class Circle1 {
    private Point center;
    private int r;

    public Circle(Point center, int r) {
        this.center = center;
        this.r = r;
    }

    public boolean contains(Point p) {
        return center.distance(p) < r;
    }

    @Override
    public String toString() {
        return "Cirlce(" + center.toString() + "," + r + ")";
    }
}
*/
public class CircleContainPoint {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int cx = scanner.nextInt();
        int cy = scanner.nextInt();
        int r = scanner.nextInt();
        int px = scanner.nextInt();
        int py = scanner.nextInt();

        Point center = new Point(cx, cy);
        Point p = new Point(px, py);

        Circle circle = new Circle(center, r);

        if (circle.contains(p)) {
            System.out.println("point" + p.toString() + " is in the " + circle.toString());
        } else {
            System.out.println("point" + p.toString() + " is not in the " + circle.toString());
        }

        scanner.close();
	}

}
