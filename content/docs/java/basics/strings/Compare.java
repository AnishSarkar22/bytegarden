//check 2 strings is they are equal or not

public class Compare {
    public static void main (String args[]){
        String s1 = "java";
        String s2 = "java";
        String s3 = new String("java");

        System.out.println(s1.equals(s2)); // true, s1 and s2 have the same content
        System.out.println(s2.equals(s3)); // true, s2 and s3 have the same content
        System.out.println(s1.intern() == s2.intern()); // true, s1 and s2 are the same literal, so both intern() calls return the same pooled object
        System.out.println(s2.intern() == s3.intern()); // true, s3 is a separate heap object, but its interned copy is the same pooled object as s2's
    }
}

// The wrong way to compare `String` objects 
/* 
String s1 = new String("java");
String s2 = new String("java");
String s3 = s2;

System.out.println(s1 == s2); // false
*/
