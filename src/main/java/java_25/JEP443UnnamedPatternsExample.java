package java_25;

public class JEP443UnnamedPatternsExample {
    public static void main(String[] args) {
        Object obj = "Hello";
        // Unnamed pattern in instanceof
        if (obj instanceof String _) {
            System.out.println("It's a String, but we don't care about the value.");
        }
        // Unnamed variable in switch pattern
        switch (obj) {
            case String _ -> System.out.println("Matched a String, value ignored.");
            default -> System.out.println("No match.");
        }
    }
}
