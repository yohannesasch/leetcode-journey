import java.util.HashMap;
import java.util.Map;

class Solution {
    public int numIdenticalPairs(int[] nums) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

        }

        int goodPairCounter = 0;
        
        for (int key : map.keySet()) {
            
            int currentNum = map.get(key);
            
            goodPairCounter += (currentNum * (currentNum -1)) / 2;
        }
        
        return goodPairCounter;
    }
}