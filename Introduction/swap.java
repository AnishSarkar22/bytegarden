package introduction;

public class swap {
    public static void main(String[] args) {
        int a=10, b=15;
        System.out.println(a+ " " +b);
        a = a^b;
        b = a^b;
        a = a^b;
        System.out.println("After Swapping:");
        System.out.println(a+ " " +b);
    }
}
