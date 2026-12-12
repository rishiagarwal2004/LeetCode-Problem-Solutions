class Solution {
    public long maxProduct(int[] nums) {
        long max = Long.MIN_VALUE;
        long secondMax = Long.MIN_VALUE;
        for(int num : nums){
            long val = Math.abs((long)num);
            if ( val > max){
                secondMax = max;
                max = val;
            }else if(val > secondMax) {
                secondMax = val;
            }
        }
       return (long) max * secondMax * 100000;
        
    }
}