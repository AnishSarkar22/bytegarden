// Example to stop the outer loop using "!stopped".
package introduction;

public class NestedLoop {
    boolean stopped = false;

    public void runNestedLoop() {
        for (int i = 0; i < 10 && !stopped; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(j + " ");
                if (i == j) {
                    stopped = true;
                    break;
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        NestedLoop nestedLoop = new NestedLoop();
        nestedLoop.runNestedLoop();
    }
}
