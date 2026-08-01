class Two_Sum {
    public int[] twoSum(int[] nums, int target) {
        int isTarget;
        int[] result = new int[2];

        for(int i=0;i<nums.length;i+=1){
            isTarget = 0;
            isTarget += nums[i];
            for(int j=0;j<nums.length;j+=1){
                if(i!=j){
                    isTarget+=nums[j];
                    if(isTarget==target){
                        result[0] = i;
                        result[1] = j;
                        return result;
                    }
                    isTarget-=nums[j];
                }
            }
        }
        return new int[0];
    }
}
