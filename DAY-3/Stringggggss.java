public class Stringggggss {
    public static void main(String[] args) {
        String str = "Hello, World!";
        int length = str.length();
        char firstChar = str.charAt(0);
        char lastChar = str.charAt(length - 1);
        String substring = str.substring(7, 12);
        String upperCase = str.toUpperCase();
        String lowerCase = str.toLowerCase();
        boolean containsHello = str.contains("Hello");
        boolean startsWithHello = str.startsWith("Hello");
        boolean endsWithWorld = str.endsWith("World!");

        System.out.println("Original String: " + str);
        System.out.println("Length: " + length);
        System.out.println("First Character: " + firstChar);
        System.out.println("Last Character: " + lastChar);
        System.out.println("Substring (7, 12): " + substring);
        System.out.println("Upper Case: " + upperCase);
        System.out.println("Lower Case: " + lowerCase);
        System.out.println("Contains 'Hello': " + containsHello);
        System.out.println("Starts with 'Hello': " + startsWithHello);
        System.out.println("Ends with 'World!': " + endsWithWorld);
    }
}
