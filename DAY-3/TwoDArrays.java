public class TwoDArrays {
    public static void main(String[] args) {
        int[][] arr = {
            {10, 20, 30, 40, 50},
            {60, 70, 80, 90, 100}
        };
        int target = 70;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == target) {
                    System.out.println(target + " found at row " + (i + 1)
                            + ", column " + (j + 1));
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println(target + " not found");
        }
    }
}
