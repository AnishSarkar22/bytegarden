// The this keyword: forgetting it, using it, returning it and passing it
class Forgot {
    String name;

    Forgot(String name) {
        name = name; // sets the parameter to itself, so the field stays null
    }
}

class Student {
    String name;
    int marks;

    Student(String name) {
        this.name = name; // this.name is the field, name is the parameter
    }

    Student addMarks(int extra) {
        marks += extra; // no parameter called marks, so this isn't needed
        return this;    // hands back the same student
    }

    void join(Course course) {
        course.add(this); // passes this student to another object
    }
}

class Course {
    void add(Student student) {
        System.out.println(student.name + " joined with " + student.marks + " marks");
    }
}

public class ThisKeyword {
    public static void main(String[] args) {
        Forgot f = new Forgot("Riya");
        System.out.println(f.name); // null

        Student s = new Student("Riya");
        System.out.println(s.name); // Riya

        s.addMarks(40).addMarks(50); // works because addMarks returns the student
        System.out.println(s.marks); // 90

        s.join(new Course()); // Riya joined with 90 marks
    }
}
