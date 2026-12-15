// The three kinds of variable: instance field, static field and local variable
class Student {
    String name;          // instance field: each student has their own
    static int count = 0; // static field: one, shared by all students

    void enroll(String newName) {
        int letters = newName.length(); // local variable: exists only during this call
        name = newName;
        count++;
        System.out.println(name + " has " + letters + " letters, student no. " + count);
    }
}

public class VariableKinds {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.enroll("Riya");  // Riya has 4 letters, student no. 1
        s2.enroll("Kabir"); // Kabir has 5 letters, student no. 2

        System.out.println(s1.name);       // Riya (s2 didn't change it)
        System.out.println(Student.count); // 2 (both students changed the same one)
    }
}
