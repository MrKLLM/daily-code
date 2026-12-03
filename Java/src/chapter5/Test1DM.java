package chapter5;

import java.sql.Date;
import java.util.Iterator;
import java.util.Scanner;

class Person{
	private String id;
	private String name;
	private Date birthday;
	
	public Person() {
		
	}
	
	public Person(String id,String name,Date birthday) {
		this.id = id;
		this.name = name;
		this.birthday = birthday;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Date getBirthday() {
		return birthday;
	}
	public void setBirthday(Date birthday) {
		this.birthday = birthday;
	}
}

class DeliveryMan extends Person{
	String[] deliveryarea;
	
	public DeliveryMan() {
		
	}
	
	public DeliveryMan(String id,String name,Date birthday,String[] deliveryarea) {
		super(id, name, birthday);
		this.deliveryarea = deliveryarea;
	}
	
	public void setDeliveryarea(String[] deliveryarea) {
		this.deliveryarea = deliveryarea;
	}
	public String getInfo() {
		StringBuilder sb = new StringBuilder();
		
		sb.append("deliveryMan info\n");
		sb.append("Id:").append(getId()).append("\n");
		sb.append("Name:").append(getName()).append("\n");
		sb.append("delivery area:");
		if (deliveryarea!=null) {
			for (int i = 0; i < deliveryarea.length; i++) {
				if (i>0) {
					sb.append(",");
				}
				sb.append(deliveryarea[i]);
			}
		}
		
		return sb.toString(); 
	}
	
	@Override
	public String toString() {
		return getInfo();
	}
	
	public boolean isArrived(String area) {
		if (deliveryarea==null) {
			return false;
		}
		for (String a : deliveryarea) {
			if (a!=null&&a.equals(area)) {
				return true;
			}
		}
		return false;
	}
}
public class Test1DM {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String[] area = { "area1", "area2", "area3", "area4", "area5" };
		DeliveryMan dMan = new DeliveryMan("007", "Bang", null, area);
		
		System.out.println(dMan.getInfo());
		
		System.out.println();
		System.out.println("input area name:");
		String str= scanner.nextLine();
		if (dMan.isArrived(str)) {
			System.out.println("yes");
		} else {
			System.out.println("sorry");
		}
	}

}
