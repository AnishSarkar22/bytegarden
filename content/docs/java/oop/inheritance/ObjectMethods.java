// Every class extends Object; Student overrides its toString, equals and hashCode

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Student {
    String name;
    int roll;

    Student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }

    @Override
    public String toString() {
        return "Student(" + name + ", " + roll + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                    // same object
        if (!(o instanceof Student s)) return false;   // not a Student
        return roll == s.roll && name.equals(s.name);  // same data
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, roll);               // same fields as equals
    }
}

public class ObjectMethods {
    public static void main(String[] args) {
        Student s1 = new Student("Riya", 7);
        Student s2 = new Student("Riya", 7);

        System.out.println(s1);                                  // Student(Riya, 7)
        System.out.println(s1 == s2);                            // false (two objects)
        System.out.println(s1.equals(s2));                       // true (same data)
        System.out.println(s1.hashCode() == s2.hashCode());      // true (equal objects, equal hash codes)

        Set<Student> set = new HashSet<>();
        set.add(s1);
        set.add(s2);
        System.out.println(set.size());                          // 1 (s2 is a duplicate)
        System.out.println(set.contains(new Student("Riya", 7))); // true
    }
}
