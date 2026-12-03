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

class Line{
    private Point p1;
    private Point p2;
    
    public Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }
    
    //返回线段的长度
    public double length() {
		return p1.distance(p2);
	}
    
    //按 (x1,y1)(x2,y2) 形式返回
    @Override
    public String toString() {
		return p1.toString() + p2.toString();
	}
}
public class LineClass {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
        int x1 = scanner.nextInt();
        int y1 = scanner.nextInt();
        int x2 = scanner.nextInt();
        int y2 = scanner.nextInt();
        
        Point p1 = new Point(x1, y1);
        Point p2 = new Point(x2, y2);
        Line line = new Line(p1, p2);
        
        System.out.printf("line %s length %.2f",line.toString(),line.length());

	}
}
