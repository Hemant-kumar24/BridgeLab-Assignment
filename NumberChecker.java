package Methods;

public class NumberChecker {
	public static int countDigits(int n) {
        return String.valueOf(n).length();
    }
    public static int[] getDigits(int n) {
        String s = String.valueOf(n);
        int[] digits = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            digits[i] = s.charAt(i) - '0';
        }
        return digits;
    }

    public static boolean isDuck(int n) {
        int[] digits = getDigits(n);
        for (int d : digits) {
            if (d == 0) {
                return true;
            }
        }
        return false;
    }
    public static boolean isArmstrong(int n) {
        int[] digits = getDigits(n);
        int len = digits.length;
        int sum = 0;
        for (int d : digits) {
            sum += Math.pow(d, len);
        }
        return sum == n;
    }
    public static void findLargestTwo(int[] arr) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int d : arr) {
            if (d > first) {
                second = first;
                first = d;
            } else if (d > second && d != first) {
                second = d;
            }
        }
        System.out.println("Largest digit: " + first + ", Second Largest: " + second);
    }
    public static void findSmallestTwo(int[] arr) {
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for (int d : arr) {
            if (d < first) {
                second = first;
                first = d;
            } else if (d < second && d != first) {
                second = d;
            }
        }
        System.out.println("Smallest digit: " + first + ", Second Smallest: " + second);
    }

    public static void main(String[] args) {
        int num = 153; 

        System.out.println("Number: " + num);
        System.out.println("Count of digits: " + countDigits(num));

        int[] digits = getDigits(num);

        System.out.println("Is Duck Number? " + isDuck(num));
        System.out.println("Is Armstrong Number? " + isArmstrong(num));

        findLargestTwo(digits);
        findSmallestTwo(digits);
    }

}
