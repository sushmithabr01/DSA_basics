public class PairsFromTwoArrays {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {4, 5};

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                System.out.println("(" + a[i] + ", " + b[j] + ")");
            }
        }
    }
}
// Time Complexity: O(n * m)
// Auxiliary Space: O(1)
