class Solution {
    public int maxArea(int[] height) {
        int final_result=0;
        int temp_result = 0;

        int n = height.length-1;

        for(int i=0;i<n;i=i){
            if(height[i]>height[n]){
                temp_result = height[n]*(n-i);
                n-=1;
            }else{
                temp_result = height[i]*(n-i);
                i+=1;
            }
            if(temp_result>final_result){
                final_result = temp_result;
            }
        }

        return final_result;
    }
}
