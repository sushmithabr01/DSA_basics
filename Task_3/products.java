public class products {
    public static void main(String[] args) {
        int num = 246;
        int product = 1;
        num = Math.abs(num);

        while(num > 0) {
            int digit = num % 10;

            product = product * digit;
            num = num % 10;
        }
        System.out.println("Product of digits:" +product);
    }
}
