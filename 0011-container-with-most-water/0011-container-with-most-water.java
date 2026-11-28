class Solution {
    public int maxArea(int[] height) {
        int mA = 0;
        int left =0; 
        int right = height.length-1;
        while(left<right){
            int area = Math.min(height[left],height[right])*(right-left);
             mA = Math.max(area,mA);
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return mA;
    }
}