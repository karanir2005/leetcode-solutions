class Solution {
    public int trap(int[] height) {

        int l = 0;
        int r = height.length-1;
        int maxL = height[l];
        int maxR = height [r];

        int count = 0;

        while (l<r){
            if (maxL < maxR){
                count = count + maxL - height[l];
                l++;
                if (maxL<height[l]){
                    maxL = height[l];
                }
            }
            else {
                count = count + maxR - height[r];
                r--;
                if (maxR<height[r]){
                    maxR = height[r];
                }
            }
        }

        return count;
        
    }
}