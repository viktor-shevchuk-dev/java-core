import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String s = " hello ";
        // System.out.println(s.length());
        // System.out.println(s.contains("he"));
        // System.out.println(s.isEmpty());
        // System.out.println(s.toUpperCase());
        // System.out.println(s.startsWith("h"));
        // System.out.println(s.endsWith(" "));
        // System.out.println(s.replace("ll", "LL"));
        // System.out.println(s.trim());
        // System.out.println(s.strip());
        // System.out.println(s.substring(0, 2));
        // System.out.println(Arrays.toString(s.getBytes()));
        // System.out.println(Arrays.toString(s.toCharArray()));
        // System.out.println(s.charAt(1));
        // System.out.println(Arrays.toString(s.split("e")));

        // System.out.println("=== String comparison ===");

        String s2 = " hello ";
        // System.out.println(s == s2);

        String s3 = new String(" hello ");
        // System.out.println(s == s3);
        // System.out.println(s.equals(s3));
        // System.out.println(s == s3.intern());

        String firstName = "Andrii";
        String firstName2 = "andrii";
        System.out.println(firstName == firstName2);
        System.out.println(firstName.equalsIgnoreCase(firstName2));

        
    }
}
