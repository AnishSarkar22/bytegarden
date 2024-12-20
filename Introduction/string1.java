// Using String Literals, Character Array, and new keyword to create a string
package introduction;

public class String1 {
    public static void main(String[] args) {
        
        // Using String Literal
        String str1 = "Java program";
        System.out.println(str1);

        // From Character Array
        char[] c = {'A', 'B', 'C', 'D'};
        String str2 = new String(c);
        // Starting from index 2, take 2 characters
        String str3 = new String(c, 2, 2); // Results in "CD"
        System.out.println(str2);
        System.out.println(str3);

        // using new keyword
        String str4 = new String("Java");
        System.out.println(str4);
    }
}
