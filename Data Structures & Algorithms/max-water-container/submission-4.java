class Solution {
    public int maxArea(int[] heights) {
        int i =0;
        int j = heights.length -1;

        int max = 0;

        while(i<j){
            int wid = j-i;
            int minHeight = Math.min(heights[i],heights[j]);
            int area = wid* minHeight;
            max = Math.max(max, area);

            if(heights[i]< heights[j]){
                i++;
            }else{
                j--;
            }
        }
        return max;

    }
}
