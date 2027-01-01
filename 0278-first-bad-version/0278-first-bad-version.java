/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int result = -1;
        int l = 1;
        int r = n;
        while(l <= r){
            int mid = l + (r-l)/2;
            if(isBadVersion(mid)){
                result = mid;
                r = mid - 1;
            }
            else{
                l = mid + 1;
            }
        }
        return result;
    }
}