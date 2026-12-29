package JavaBasics.Practical.JavaBasics;

public class stringEqualsAndequalsequals {
    public static void main(String[] args){

        // s1 and s2 refer to the same String Pool object, so s1 == s2 returns true.
        // s1 and s3 refer to different objects because new String() creates a new object, so s1 == s3 returns false.
        // equals() compares the character sequences, so both comparisons return true.

        String s1 = "HELLO";
        String s2 = "HELLO";
        String s3 = new String("HELLO");

        // Comparing object references
        System.out.println(s1 == s2);
        System.out.println(s1 == s3);

        // Comparing string contents
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));
    }
}
