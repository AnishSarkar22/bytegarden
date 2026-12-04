// Common StringBuilder mistakes: equals(), toString(), exclusive end index, substring()
public class BuilderPitfalls {

    public static void main(String[] args) {
        // 1. equals() is not overridden: it compares objects, not content
        StringBuilder a = new StringBuilder("hi");
        StringBuilder b = new StringBuilder("hi");
        System.out.println(a.equals(b));                       // false (different objects)
        System.out.println(a.toString().equals(b.toString())); // true (same content)
        System.out.println(a.compareTo(b) == 0);               // true (since Java 11)

        // 2. A StringBuilder is not a String
        // String s = a;              // compile error: incompatible types
        String s = a.toString();      // convert first
        System.out.println(s.length()); // 2
        System.out.println(a);        // hi (println calls toString() for you)

        // 3. The end index of delete() and replace() is exclusive
        StringBuilder hello = new StringBuilder("Hello");
        hello.delete(0, 2);           // removes index 0 and 1 only
        System.out.println(hello);    // llo

        // 4. substring() returns a new String and leaves the builder unchanged
        StringBuilder text = new StringBuilder("Hello World");
        String part = text.substring(0, 5);
        System.out.println(part);     // Hello
        System.out.println(text);     // Hello World

        // 5. + inside append() builds a temporary String first; chain instead
        String first = "Riya", last = "Sen";
        StringBuilder name = new StringBuilder();
        name.append(first).append(" ").append(last); // better than append(first + " " + last)
        System.out.println(name);     // Riya Sen

        // 6. StringBuffer has the same methods (and the same equals() behaviour)
        StringBuffer buf = new StringBuffer("abc");
        buf.append("def").reverse();
        System.out.println(buf);      // fedcba
    }
}
