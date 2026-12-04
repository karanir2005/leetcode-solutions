class Solution {
    public int search(int[] nums, int target) {

        int l=0;
        int r=nums.length-1;

        while (l<=r){ //need last element check too
            int mid = l + (r-l)/2;

            if (nums[mid]==target) return mid;

            if (nums[l]<=nums[mid]){ //need <= for windows of length 1
                if (nums[l]==target) return l;
                if (nums[mid] == target) return mid;

                if (nums[l]<target && nums[mid]>target){
                    l=l+1;
                    r=mid-1;
                }
                else{
                    l=mid+1;
                }
            }

            else{
                if (nums[mid]==target) return mid;
                if (nums[r] == target) return r;
                
                if (nums[mid]<target && nums[r]>target){
                    l=mid+1;
                    r=r-1;
                }
                else{
                    r=mid-1;
                }
            }
        }

        return -1;

    }
}