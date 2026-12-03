// A static variable has one copy shared by every object; an instance variable has one copy per object

class Student {
    String name;                       // instance: each student has their own
    static int count = 0;              // static: one shared counter
    static String college = "City College";

    Student(String name) {
        this.name = name;
        count++;                       // every new student adds to the same counter
    }
}

public class StaticVariable {
    public static void main(String[] args) {
        Student s1 = new Student("Anish");
        Student s2 = new Student("Riya");
        Student s3 = new Student("Rahul");

        System.out.println("Count: " + Student.count);     // Count: 3
        System.out.println("Names: " + s1.name + ", " + s2.name + ", " + s3.name); // Names: Anish, Riya, Rahul

        // One copy: changing it through the class changes it for every student
        Student.college = "Metro College";
        System.out.println(s1.name + " studies at " + Student.college); // Anish studies at Metro College
        System.out.println(s3.name + " studies at " + Student.college); // Rahul studies at Metro College
    }
}
