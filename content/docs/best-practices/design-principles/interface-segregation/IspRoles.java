// ISP applied: one small interface per capability, so a Robot only promises what it can do.
public class IspRoles {
    public static void main(String[] args) {
        Human human = new Human();
        Robot robot = new Robot();

        human.work();
        robot.work();

        lunch(human);
        // lunch(robot); // does not compile: Robot is not Eatable
    }

    static void lunch(Eatable eater) {
        eater.eat();
    }
}

interface Workable { void work(); }
interface Eatable { void eat(); }
interface Sleepable { void sleep(); }

class Human implements Workable, Eatable, Sleepable {
    public void work() { System.out.println("Human works"); }
    public void eat() { System.out.println("Human eats"); }
    public void sleep() { System.out.println("Human sleeps"); }
}

class Robot implements Workable { // nothing to fake
    public void work() { System.out.println("Robot works"); }
}
