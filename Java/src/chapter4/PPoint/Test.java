package PPoint;

import java.util.Scanner;
/*
class Point{
	private int x;
	private int y;
	
	public Point() {
		this.x = 0;
		this.y = 0;
		
	}
	
	public Point(int x,int y) {
			this.x = x;
			this.y = y;
		}

	public Point(int x) {
			this.x = x;
			this.y = x;
	}
	//计算当前点到原点(0,0)的距离
	public double distance() {
		return Math.sqrt(this.x*this.x+this.y*this.y);
	}
	
	//计算当前点到另一坐标(x,y)之间的距离
	public double distance(int x,int y) {
		int dx = this.x - x;
        int dy = this.y - y;
		return Math.sqrt(dx * dx + dy * dy);
	}
	
	public double distance(Point other) {
		return distance(other.x,other.y);
	}
	@Override
	public String toString() {
		return "(" + x + "," + y + ")";
	}
}
*/
	
public class Test {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
        int i1 = scanner.nextInt();
        int i2 = scanner.nextInt();
        int i3 = scanner.nextInt();
        int i4 = scanner.nextInt();
        int i5 = scanner.nextInt();
        
        Point p1 = new Point(i1, i2);
        
        Point p2 = new Point(i3);
        
//        System.out.printf("%.2f\n%.2f\n%.2f\n%.2f\n", p1.distance(), p2.distance(), p1.distance(i4,i5), p1.distance(p2));
        
        
        
        

	}

}
