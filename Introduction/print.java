package introduction;

public class Print {
    public static void main(String[] args) {
        int a = 1, b = 2, c = 3;

        System.out.println("Values: " + a + ", " + b + ", " + c);

        System.out.printf("Values: %d, %d, %d", a, b, c);

        System.out.format("Values: %d, %d, %d", a, b, c); 

    }
}
