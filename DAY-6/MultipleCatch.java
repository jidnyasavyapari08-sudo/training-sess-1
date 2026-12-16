public class MultipleCatch {
    public static void main(String[] args) {
        try {
            int[] values = {10, 20};
            System.out.println(values[5]);}
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid array position.");
                        } catch (Exception e) {
                            System.out.println("Some other problem occured.");
                        }
                    }
                }
