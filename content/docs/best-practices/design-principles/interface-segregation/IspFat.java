// ISP violation: Robot must implement eat() and sleep() even though it can't, so it fails at run time.
public class IspFat {
    public static void main(String[] args) {
        Worker robot = new Robot();
        robot.work();
        try {
            robot.eat(); // compiles, because Worker has eat()
        } catch (UnsupportedOperationException e) {
            System.out.println("Runtime surprise: " + e.getMessage());
        }
    }
}

interface Worker {
    void work();
    void eat();
    void sleep();
}

class Robot implements Worker {
    public void work() { System.out.println("Robot works"); }
    public void eat() { throw new UnsupportedOperationException("Robots do not eat"); }
    public void sleep() { throw new UnsupportedOperationException("Robots do not sleep"); }
}
