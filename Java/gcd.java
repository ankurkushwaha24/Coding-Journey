import java.util.HashMap;

public class gcd {

    public static boolean hasGroupsSizeX(int[] deck) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of each number
        for (int num : deck) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int gcd = 0;

        // Calculate GCD of all frequencies
        for (int count : map.values()) {
            gcd = findGCD(gcd, count);
        }

        return gcd >= 2;
    }

    // GCD function
    public static int findGCD(int a, int b) {

        if (b == 0) {
            return a;
        }

        return findGCD(b, a % b);
    }

    public static void main(String[] args) {

        int[] deck = {1, 1, 2, 2, 2, 2};

        boolean result = hasGroupsSizeX(deck);

        System.out.println("Output: " + result);
    }
}