public class CopyArray {
    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};
        int[] copy = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }

        System.out.print("Copied array: ");
        for (int value : copy) {
            System.out.print(value + " ");
        }
    }
}
// Time Complexity: O(n)
// Auxiliary Space: O(n) for the copied array
