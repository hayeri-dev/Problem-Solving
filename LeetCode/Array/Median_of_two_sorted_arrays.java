class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] merged_array = new int[nums1.length+nums2.length];

        //bulding the merged array
        for(int i=0;i<merged_array.length;i+=1){
            if(i<nums1.length){
                merged_array[i] = nums1[i];
            }else{
                merged_array[i] = nums2[i-nums1.length];
            }
        }
        //sorting
        for(int j=0;j<merged_array.length;j+=1){
            for(int i=0;i<merged_array.length-j-1;i+=1){
                if(merged_array[i]>merged_array[i+1]){
                    int temp;
                    temp = merged_array[i];
                    merged_array[i] = merged_array[i+1];
                    merged_array[i+1] = temp;
                }
            }
        }


        //calculating the median
        if(merged_array.length%2 == 1){
            double median = merged_array[merged_array.length/2];
            return median;
        }else{
            double median = (merged_array[merged_array.length/2] + merged_array[merged_array.length/2-1])/2.0;
            return median;
        }


    }
}
