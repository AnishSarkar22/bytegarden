// A POJO models a real-world Student: fields, constructor, getters and setters. Adding behaviour makes it a rich domain model
class Student {
    private String name;
    private int age;
    private int roll;
    private String college;

    public Student(String name, int age, int roll, String college) {
        this.name = name;
        this.age = age;
        this.roll = roll;
        this.college = college;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }
}

// Same data, plus a bit of business logic: a rich domain model
class RichStudent {
    private String name;
    private int daysPresent;

    public RichStudent(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getDaysPresent() {
        return daysPresent;
    }

    public void markAttendance() {
        daysPresent++;
    }
}

record StudentRecord(String name, int age, int roll, String college) {
}

public class PojoDemo {
    public static void main(String[] args) {
        // Anemic model: only data, no behaviour
        Student s = new Student("Asha", 20, 7, "NIT");
        System.out.println(s.getName() + ", " + s.getAge() + ", " + s.getRoll() + ", " + s.getCollege());
        // Asha, 20, 7, NIT

        s.setCollege("IIT");
        System.out.println(s.getCollege()); // IIT

        // Rich domain model: the class also has behaviour
        RichStudent r = new RichStudent("Asha");
        r.markAttendance();
        r.markAttendance();
        System.out.println(r.getName() + " was present " + r.getDaysPresent() + " days"); // Asha was present 2 days

        // A record: the short way to write the data-only version
        StudentRecord rec = new StudentRecord("Asha", 20, 7, "NIT");
        System.out.println(rec); // StudentRecord[name=Asha, age=20, roll=7, college=NIT]
    }
}
