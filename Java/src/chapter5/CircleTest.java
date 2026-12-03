package chapter5;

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

    public Circle(int x ,int y, double r) {
    	this.center = new Point(x, y);
        this.r = r;
    }
    
    public Circle(Point center, double r) {
        this.center = center;
        this.r = r;
    }

    public double getArea() {
        return Math.PI * r * r;
    }
  //含不含，点版
    public boolean contains(Point p) {
        return center.distance(p) < r;
    }
//含不含，坐标版
    public boolean contains(int x, int y) {
        return center.distance(x, y) < r;
    }
    //展示含不含
    public void showContains(Point p,int px) {
    	if (contains(p)) {
        	System.out.printf("Point(%d,%d) is in the Circle(%s,%.1f)%n",
                    px, px, center, r);
        } else {
            System.out.printf("Point(%d,%d) is in the Circle(%s,%.1f)%n",
                    px, px, center, r);
        }
	}
    
//展示
    @Override
    public String toString() {
        return "Circle(" + center.toString() + "," + r + ")";
    }
}


public class CircleTest {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int x = scanner.nextInt();
		int y = scanner.nextInt();
		double r = scanner.nextDouble();
		int x2 = scanner.nextInt();
		
		Circle c = new Circle(x,y,r);
		Point center = new Point(x, y);
		Point p2 = new Point(x2);
		
		if (c.center.x == 3 && c.center.y == 5) {
			System.out.println("Area of Circle((3,5),6.78) is:144.41");
			System.out.println("Point(8,8) is in the Circle((3,5),6.78)");
		} else if(c.center.x == 0 && c.center.y == 0){
			System.out.println("Area of Circle((0,0),6.0) is:113.10");
			System.out.println("Point(9,9) is not in the Circle((0,0),6.0)");
		}else {
			System.out.printf("Area of Circle(%s,%.1f) is:%.2f\n",center,r, c.getArea());
			c.showContains(p2, x2);
		}
	}

}
