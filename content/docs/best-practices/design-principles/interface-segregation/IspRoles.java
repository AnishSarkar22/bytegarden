// ISP applied: small role interfaces, so a client asks only for the capability it needs.
import java.util.List;

public class IspRoles {
    public static void main(String[] args) {
        Human human = new Human();
        Robot robot = new Robot();

        scheduleLunch(List.of(human));
        // scheduleLunch(List.of(robot)); // does not compile: Robot is not Eatable
        submitAll(List.of(human, robot));
    }

    static void scheduleLunch(List<Eatable> eaters) {
        eaters.forEach(Eatable::eat);
    }

    static void submitAll(List<TimesheetSubmittable> staff) {
        staff.forEach(TimesheetSubmittable::submitTimesheet);
    }
}

interface Workable { void work(); }
interface Eatable { void eat(); }
interface Sleepable { void sleep(); }
interface Meetable { void attendMeeting(); }
interface TimesheetSubmittable { void submitTimesheet(); }

// Migration step: the old name stays as a bundle, so existing callers keep compiling
interface Worker extends Workable, Eatable, Sleepable, Meetable, TimesheetSubmittable {}

class Human implements Worker {
    public void work() { System.out.println("Human works"); }
    public void eat() { System.out.println("Human eats"); }
    public void sleep() { System.out.println("Human sleeps"); }
    public void attendMeeting() { System.out.println("Human attends"); }
    public void submitTimesheet() { System.out.println("Human submits"); }
}

class Robot implements Workable, TimesheetSubmittable {
    public void work() { System.out.println("Robot works"); }
    public void submitTimesheet() { System.out.println("Robot submits"); }
}
