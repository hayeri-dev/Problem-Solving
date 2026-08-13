class Solution {
    public int romanToInt(String s) {
        int final_result = 0;
        HashMap<Character,Integer> roman_signs = new HashMap<>();
        roman_signs.put('M',1000);
        roman_signs.put('D',500);
        roman_signs.put('C',100);
        roman_signs.put('L',50);
        roman_signs.put('X',10);
        roman_signs.put('V',5);
        roman_signs.put('I',1);
        
        for(int i=0 ;i<s.length();i+=1){

            if( i < s.length()-1 && roman_signs.get(s.charAt(i)) < roman_signs.get(s.charAt(i+1))){
                final_result += roman_signs.get(s.charAt(i)) *-1;
            }else{
                final_result += roman_signs.get(s.charAt(i));
            }
        }

        return final_result;
    }
}
