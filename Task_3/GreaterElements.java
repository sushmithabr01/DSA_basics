public class GreaterElements {
    public static void main(String[] args) {

        int arr[] = {10, 25, 30, 45, 50};

        int number = 30;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > number) {
                count++;
            }
        }

        System.out.println("Greater Elements Count: " + count);
    }
}

