package introduction;

public class bitwise {
    public static void main(String[] args) {
        int x=-0b1010;
        int y;
        y=x>>>1;

        System.out.println("x = "+x);
        System.out.println("y = "+y);

        System.out.println(String.format("Binary form of x= %s", Integer.toBinaryString(x)));
        System.out.println(String.format("Binary form of y= %32s", Integer.toBinaryString(y)));
    }
}
