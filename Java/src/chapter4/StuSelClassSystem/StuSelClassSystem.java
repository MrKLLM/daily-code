package StuSelClassSystem;

import java.util.Scanner;

class Course {
    private String course_name;
    private int course_hours;

    public Course(String course_name, int course_hours) {
        this.course_name = course_name;
        this.course_hours = course_hours;
    }

    public String getCourseName() { return this.course_name; }
    public void setCourseName(String name) { this.course_name = name; }
    public int getCourseHours() { return this.course_hours; }
    public void setCourseHours(int course_hours) { this.course_hours = course_hours; }
}

class Student {
    private static int count = 0;
    private String name;
    private String grade;
    private int course_count;
    private Course[] courses;

    public Student(String name, String grade, int course_count) {
        this.name = name;
        this.grade = grade;
        this.course_count = course_count;
        this.courses = new Course[course_count];
        count++;
    }

    private static int getCount() { return count; }
    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }
    public String getGrade() { return this.grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public int getCourse_count() { return this.course_count; }
    public void setCourse_count(int course_count) { this.course_count = course_count; }

    public void setCourse(int t, String c_name, int c_hours) {
        this.courses[t] = new Course(c_name, c_hours);
    }

    public int getHours() {
        int totalHours = 0;
        for (int i = 0; i < this.course_count; i++) {
            totalHours += this.courses[i].getCourseHours();
        }
        return totalHours;
    }

    public void ShowMessage() {
        // 严格按照题目要求的输出格式
        System.out.println(this.name + " " + this.grade + " grade");
        System.out.println("courses:");
        for (int i = 0; i < this.course_count; i++) {
            System.out.println("(" + (i + 1) + ")" + this.courses[i].getCourseName() + ":" + this.courses[i].getCourseHours() + " hour");
        }
        System.out.println("hours:" + this.getHours());
    }
}

public class StuSelClassSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. 读取学生人数
        int stuNum = sc.nextInt();
        System.out.print("input student count:");
        Student[] students = new Student[stuNum];

        // 2. 读取学生信息
        for (int i = 0; i < stuNum; i++) {
            // 提示语按照样例，直接打印
            System.out.print("input no " + (i + 1) + " student name:");
            String name = sc.next(); // 换成 next() 就不会因为换行符报错
            
            System.out.print("input no " + (i + 1) + " student grade:");
            String grade = sc.next();
            
            System.out.print("input no " + (i + 1) + " student course count:");
            int courseCount = sc.nextInt();

            Student student = new Student(name, grade, courseCount);

            // 读取课程信息
            for (int j = 0; j < courseCount; j++) {
                System.out.print("input no " + (j + 1) + " course name:");
                String cName = sc.next();
                
                System.out.print("input no " + (j + 1) + " course hour:");
                int cHour = sc.nextInt();

                student.setCourse(j, cName, cHour);
            }
            students[i] = student;
        }
        // 3. 输出学生信息 (注意：样例输出中第一行前面有个空行，这里用 \n 处理)
        for (int i = 0; i < stuNum; i++) {
            System.out.println("no " + (i + 1) + " student information:");
            students[i].ShowMessage();
            System.out.println(); // 每个学生信息之后空一行
        }
        
        sc.close();
    }
}

