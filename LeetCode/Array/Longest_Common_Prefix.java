class Solution {
    public String longestCommonPrefix(String[] strs) {
        String shortest_string = findShortestString(strs);
        boolean flag;
        String result = "";

        for(int i=1;i<=shortest_string.length();i+=1){
            flag = false;
            String temp_prefix = shortest_string.substring(0,i);
            for(int j=0 ; j<strs.length;j+=1){  
                if(!strs[j].substring(0,i).equals(temp_prefix)){
                    flag = true;
                    break;
                }
            }
            if(flag){
                return result;
            }else {
                result = temp_prefix;
            }
        }
        return result;
    }

    public String findShortestString(String[] strs){
        int shortest_index = 0;

        for(int i=0;i<strs.length;i+=1) {
            if (strs[i].length() < strs[shortest_index].length()) {
                shortest_index = i;
            }
        }
        return strs[shortest_index];
    }
}
