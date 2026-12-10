import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Store each number's current index
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }

        // Apply each replacement operation
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            // Retrieve index, update array, and update the map
            int index = indexMap.get(oldVal);
            nums[index] = newVal;

            indexMap.remove(oldVal);
            indexMap.put(newVal, index);
        }

        return nums;
    }
}
