

public class ParseUserInput {
    public static void main(String[] args) {

    String input = "12A";
    try{
        int number = Integer.parseInt(input);
    } catch (NumberFormatException e) {
        System.out.println("Please provide digits only.");
    } finally {
        System.out.println("Input processing finished.");
    }
}
}