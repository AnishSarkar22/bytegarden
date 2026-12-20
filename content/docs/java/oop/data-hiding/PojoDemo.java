// A POJO: private fields, constructors, getters and setters, nothing else. A record is the short way to write one
class Student {
    private String name;
    private int roll;

    public Student() {
    }

    public Student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    @Override
    public String toString() {
        return "Student(" + name + ", " + roll + ")";
    }
}

record StudentRecord(String name, int roll) {
}

public class PojoDemo {
    // Use case: the data travels as one object between parts of the program
    static Student findStudent() {
        return new Student("Asha", 7);
    }

    static void printCard(Student s) {
        System.out.println(s.getName() + " has roll number " + s.getRoll());
    }

    public static void main(String[] args) {
        Student s = findStudent();
        printCard(s); // Asha has roll number 7

        s.setRoll(8);
        System.out.println(s); // Student(Asha, 8)

        StudentRecord r = new StudentRecord("Asha", 7);
        System.out.println(r);        // StudentRecord[name=Asha, roll=7]
        System.out.println(r.name()); // Asha
    }
}
