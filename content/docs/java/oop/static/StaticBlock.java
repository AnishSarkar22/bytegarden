// A static block runs once, when its class is first used; a constructor runs for every object

class Squares {
    static int[] table = new int[5];

    static {
        System.out.println("Squares: static block runs");
        for (int i = 0; i < table.length; i++) {
            table[i] = i * i;     // setup that needs a loop, not just one line
        }
    }
}

public class StaticBlock {
    static {
        System.out.println("1. Static block");
    }

    StaticBlock() {
        System.out.println("3. Constructor");
    }

    public static void main(String[] args) {
        System.out.println("2. Main");
        new StaticBlock();
        new StaticBlock();

        System.out.println("Before using Squares");
        System.out.println(Squares.table[3]); // 9 (first use of Squares: its static block runs now)
        System.out.println(Squares.table[4]); // 16 (the block does not run again)
    }
}
