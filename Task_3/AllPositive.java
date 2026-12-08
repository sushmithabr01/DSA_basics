public class AllPositive {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        boolean positive = true;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] <= 0) {
                positive = false;
                break;
            }
        }

        if (positive) {
            System.out.println("All Elements Are Positive");
        } else {
            System.out.println("All Elements Are Not Positive");
        }
    }
}

