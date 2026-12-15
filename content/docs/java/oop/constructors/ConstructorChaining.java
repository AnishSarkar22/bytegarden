// Constructor chaining: each constructor fills in one missing value and passes the rest on with this(...)
class Student {
    String name;
    int age;
    String college;

    Student() {
        this("Unknown"); // calls Student(String)
        System.out.println("1. Student() done");
    }

    Student(String name) {
        this(name, 18); // calls Student(String, int)
        System.out.println("2. Student(name) done");
    }

    Student(String name, int age) {
        this(name, age, "Not joined yet"); // calls Student(String, int, String)
        System.out.println("3. Student(name, age) done");
    }

    // The only constructor that sets the fields
    Student(String name, int age, String college) {
        this.name = name;
        this.age = age;
        this.college = college;
        System.out.println("4. Student(name, age, college) done");
    }

    void show() {
        System.out.println(name + ", " + age + ", " + college);
    }
}

public class ConstructorChaining {
    public static void main(String[] args) {
        Student s1 = new Student();
        // 4. Student(name, age, college) done
        // 3. Student(name, age) done
        // 2. Student(name) done
        // 1. Student() done
        s1.show(); // Unknown, 18, Not joined yet

        Student s2 = new Student("Riya", 20);
        // 4. Student(name, age, college) done
        // 3. Student(name, age) done
        s2.show(); // Riya, 20, Not joined yet
    }
}
