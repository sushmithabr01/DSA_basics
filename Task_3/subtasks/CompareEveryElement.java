public class CompareEveryElement {
    public static void main(String[] args) {
        int[] arr = {2, 4, 2, 5, 4};

        System.out.println("Matching pairs:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i] + " at indexes " + i + " and " + j);
                }
            }
        }
    }
}
// Time Complexity: O(n^2)
// Auxiliary Space: O(1)
