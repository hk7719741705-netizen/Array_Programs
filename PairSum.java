public class PairSum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 4, 5, 9, 11};
        int sum = 13;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == sum) {
                    System.out.println("Pair: (" + arr[i] + ", " + arr[j] + ")");
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No pair found");
    }
}
