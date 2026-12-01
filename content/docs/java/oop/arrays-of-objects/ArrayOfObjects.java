// Arrays of objects: the array holds references, and each object is created separately
class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    void printMarks() {
        System.out.println(name + ": " + marks);
    }
}

public class ArrayOfObjects {

    public static void main(String[] args) {
        // 1. new Student[3] creates only the array: 3 empty slots
        Student[] empty = new Student[3];
        System.out.println(empty[0]);     // null
        try {
            empty[0].printMarks();        // no Student in slot 0
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: slot 0 is empty");
        }

        // 2. Array initializer: creates the array and the objects together
        Student[] team = { new Student("Kiran", 74), new Student("Meera", 88) };
        System.out.println(team.length);  // 2

        // 3. new + a loop: works for any size
        String[] names = { "Rahul", "Priya", "Amit" };
        int[] marks = { 85, 92, 78 };
        Student[] students = new Student[names.length];
        for (int i = 0; i < students.length; i++) {
            students[i] = new Student(names[i], marks[i]);
        }

        // 4. for-each: visit every Student in the array
        for (Student s : students) {
            s.printMarks();
        }
        // Rahul: 85
        // Priya: 92
        // Amit: 78

        // 5. One loop works however many students there are
        Student top = students[0];
        for (Student s : students) {
            if (s.marks > top.marks) {
                top = s;
            }
        }
        System.out.println("Topper: " + top.name); // Topper: Priya

        // 6. Two slots can refer to the same object
        Student[] pair = new Student[2];
        Student shared = new Student("Neha", 60);
        pair[0] = shared;
        pair[1] = shared;
        pair[0].marks = 95;               // change it through slot 0
        System.out.println(pair[1].marks); // 95 (slot 1 sees the change)
        System.out.println(pair[0] == pair[1]); // true (same object)
    }
}
