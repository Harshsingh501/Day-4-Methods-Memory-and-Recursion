public class SumOfDigits {

    public static int sumDigits(int n) {

        // Base case
        if (n < 10) {
            return n;
        }

        // Recursive case
        return (n % 10) + sumDigits(n / 10);
    }

    public static void main(String[] args) {
        int result = sumDigits(253);
        System.out.println("Sum = " + result);
    }
}
