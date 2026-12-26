public class OptimalString{

    public static String optimalDivision(int[] nums) {

        int n = nums.length;

        if (n == 1) {
            return nums[0] + "";
        }

        if (n == 2) {
            return nums[0] + "/" + nums[1];
        }

        String ans = nums[0] + "/(";

        for (int i = 1; i < n; i++) {

            ans += nums[i];

            if (i != n - 1) {
                ans += "/";
            }
        }

        ans += ")";

        return ans;
    }

    public static void main(String[] args) {

        int[] nums = {6, 2, 3, 4};

        System.out.println(optimalDivision(nums));
    }
}