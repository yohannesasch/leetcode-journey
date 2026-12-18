import java.util.Arrays;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        long dist = Arrays.stream(nums).distinct().count();
        
        if (nums.length > dist) {
            return true;
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna