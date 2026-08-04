class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max_length = 0;
        int last_index = 0;
        char new_char;
        String temp_string = "";

        for (int i = 0; i < s.length(); i++) {
            new_char = s.charAt(i);
            last_index = temp_string.indexOf(new_char);

            if(last_index==-1){
                temp_string += new_char;
            }else{
                temp_string = temp_string.substring(last_index+1,temp_string.length());
                temp_string += new_char;
            }
            if(temp_string.length()>max_length){
                max_length = temp_string.length();
            }
        }

        return max_length;
    }
}
