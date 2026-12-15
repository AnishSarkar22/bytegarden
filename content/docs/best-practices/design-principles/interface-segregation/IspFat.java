// ISP violation: Robot must implement methods it can't support, so the failure moves to run time.
import java.util.List;

public class IspFat {
    public static void main(String[] args) {
        List<Worker> workers = List.of(new Human(), new Robot());
        for (Worker worker : workers) {
            worker.work();
            try {
                worker.eat(); // the scheduler only sees "Worker", so this compiles for a robot
            } catch (UnsupportedOperationException e) {
                System.out.println("Runtime surprise: " + e.getMessage());
            }
        }
    }
}

interface Worker {
    void work();
    void eat();
    void sleep();
    void attendMeeting();
    void submitTimesheet();
}

class Human implements Worker {
    public void work() { System.out.println("Human works"); }
    public void eat() { System.out.println("Human eats"); }
    public void sleep() { System.out.println("Human sleeps"); }
    public void attendMeeting() { System.out.println("Human attends"); }
    public void submitTimesheet() { System.out.println("Human submits"); }
}

class Robot implements Worker {
    public void work() { System.out.println("Robot works"); }
    public void eat() { throw new UnsupportedOperationException("Robots do not eat"); }
    public void sleep() { throw new UnsupportedOperationException("Robots do not sleep"); }
    public void attendMeeting() { throw new UnsupportedOperationException("Robots do not attend"); }
    public void submitTimesheet() { System.out.println("Robot submits"); }
}
