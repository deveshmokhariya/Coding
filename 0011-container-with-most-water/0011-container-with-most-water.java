class Solution {
    public int maxArea(int[] height) {
        int i = 0; 
        int j = height.length - 1;
        int maxArea = 0;
        while(i<j){
            int curr = (j-i)*Math.min(height[i], height[j]);
            maxArea = Math.max( maxArea, curr);
            if(height[i] < height[j]){
                i++;
            }
            else if(height[i] > height[j]){
                j--;
            }
            else{
                i++;
                j--;
            }
        }
        return maxArea;
    }
}