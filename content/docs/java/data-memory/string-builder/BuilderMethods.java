// StringBuilder methods: one object changed in place, method chaining, and length vs capacity
public class BuilderMethods {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello World");
        sb.insert(5, ",");            // insert at index 5
        System.out.println(sb);       // Hello, World
        sb.delete(0, 7);              // remove index 0 to 6 (end is exclusive)
        System.out.println(sb);       // World
        sb.replace(0, 5, "Java");     // replace index 0 to 4
        System.out.println(sb);       // Java
        sb.setCharAt(0, 'L');         // change one character
        System.out.println(sb);       // Lava
        sb.append(" lamp");           // add to the end
        System.out.println(sb);       // Lava lamp
        sb.reverse();
        System.out.println(sb);       // pmal avaL
        sb.deleteCharAt(0);           // remove one character
        System.out.println(sb);       // mal avaL

        // Most methods return the same object, so calls can be chained
        String card = new StringBuilder()
                .append("Name: ").append("Riya")
                .append(", Age: ").append(21)
                .toString();
        System.out.println(card);     // Name: Riya, Age: 21

        // Building text in a loop: one object, no new String each time
        StringBuilder nums = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            nums.append(i).append(i < 5 ? "," : "");
        }
        System.out.println(nums);     // 1,2,3,4,5

        // Palindrome check with reverse()
        String word = "level";
        String reversed = new StringBuilder(word).reverse().toString();
        System.out.println(word.equals(reversed)); // true

        // Length (characters stored) vs capacity (room in the internal array)
        StringBuilder c = new StringBuilder();
        System.out.println(c.length() + " " + c.capacity());  // 0 16
        c.append("Hello");
        System.out.println(c.length() + " " + c.capacity());  // 5 16
        c.append("123456789012");                            // now 17 characters
        System.out.println(c.length() + " " + c.capacity());  // 17 34 (grew to 16 * 2 + 2)
        System.out.println(new StringBuilder("Hi").capacity()); // 18 (2 + 16)

        c.setLength(0);               // clear it, keeping the same object
        System.out.println("[" + c + "] " + c.length()); // [] 0
    }
}
