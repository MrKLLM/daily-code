package StudentManegementSystem;

import java.util.Iterator;

class Student{
	private String id;
	private String name;
	private String gender;
	private int age;
	// 记录学生总数的静态成员变量（属于类，所有对象共享）
	private static int count = 0;
    public Student() {
        count++; // 每创建一个对象，总数加1
    }
    
    public Student(String id, String name, String gender, int age) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        count++; // 每创建一个对象，总数加1
    }
    
    public static int getCount() {
        return count;
    }
    // 数据成员的访问接口
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    @Override
    public String toString() {
        return id + "," + name + "," + gender + "," + age;
    }
}

public class StudentTest {

	public static void main(String[] args) {
        Student stu1 = new Student("007", "Bang", "m", 40);
        Student stu2 = new Student("009", "Rose", "f", 41);
        
        Student[] students = new Student[2];
        students[0] = stu1;
        students[1] = stu2;
        
        
        System.out.println(stu1.toString());
        System.out.println(stu2.toString());
        System.out.println("Student Count: " + Student.getCount());
        
        
        for (Student student : students) {
			System.out.println(student);
		}
        System.out.println("Student Count: " + Student.getCount());
	}

}
