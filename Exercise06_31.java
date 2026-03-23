import java.util.Scanner;

public class Exercise06_31 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a credit card number: ");
        long number = input.nextLong();

        if (isValid(number)) {
            System.out.println(number + " is valid");
        } else {
            System.out.println(number + " is invalid");
        }
    }

    // checks if the card is valid
    public static boolean isValid(long number) {
        int size = getSize(number);

        // check length
        if (size < 13 || size > 16) {
            return false;
        }

        // check starting numbers
        if (!prefixMatched(number, 4) &&
            !prefixMatched(number, 5) &&
            !prefixMatched(number, 37) &&
            !prefixMatched(number, 6)) {
            return false;
        }

        int total = sumOfDoubleEvenPlace(number) + sumOfOddPlace(number);

        if (total % 10 == 0) {
            return true;
        } else {
            return false;
        }
    }

    // step 2
    public static int sumOfDoubleEvenPlace(long number) {
        int sum = 0;
        boolean even = false;

        while (number > 0) {
            int digit = (int)(number % 10);

            if (even) {
                sum += getDigit(digit * 2);
            }

            even = !even;
            number /= 10;
        }

        return sum;
    }

    // turns double digit into single digit
    public static int getDigit(int number) {
        if (number < 10) {
            return number;
        } else {
            return (number / 10) + (number % 10);
        }
    }

    // step 3
    public static int sumOfOddPlace(long number) {
        int sum = 0;
        boolean odd = true;

        while (number > 0) {
            int digit = (int)(number % 10);

            if (odd) {
                sum += digit;
            }

            odd = !odd;
            number /= 10;
        }

        return sum;
    }

    // checks prefix
    public static boolean prefixMatched(long number, int d) {
        long prefix = getPrefix(number, getSize(d));
        return prefix == d;
    }

    // count digits
    public static int getSize(long d) {
        int count = 0;

        while (d > 0) {
            count++;
            d /= 10;
        }

        return count;
    }

    // get first k digits
    public static long getPrefix(long number, int k) {
        int size = getSize(number);

        if (size < k) {
            return number;
        }

        for (int i = 0; i < size - k; i++) {
            number /= 10;
        }

        return number;
    }
}