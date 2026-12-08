public class LargestDigit {
    public static void main(String[] args) {

        int num = 58392;
        num = Math.abs(num);
        int max = 0;

        while (num > 0) {

            int digit = num % 10;
            if (digit > max) {
                max = digit;
            }

            num = num / 10;
        }

        System.out.println("Largest Digit: " + max);
    }
}
