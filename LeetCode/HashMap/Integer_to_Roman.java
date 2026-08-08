class Solution {
//    List<Integer> roman_keys = roman_numbers.keySet().stream().sorted(Comparator.reverseOrder()).toList();
    int[] roman_keys = {1000,500,100,50,10,5,1};
//    List<Integer> roman_numbers_49_keys = roman_numbers_starting_49.keySet().stream().sorted(Comparator.reverseOrder()).toList();
    int[] roman_numbers_49_keys = {900,400,90,40,9,4};

    public String intToRoman(int num) {

        HashMap<Integer,String> roman_numbers = new HashMap<>();
        roman_numbers.put(1000,"M");
        roman_numbers.put(500,"D");
        roman_numbers.put(100,"C");
        roman_numbers.put(50,"L");
        roman_numbers.put(10,"X");
        roman_numbers.put(5,"V");
        roman_numbers.put(1,"I");

        HashMap<Integer,String> roman_numbers_starting_49 = new HashMap<>();
        roman_numbers_starting_49.put(900,"CM");
        roman_numbers_starting_49.put(400,"CD");
        roman_numbers_starting_49.put(90,"XC");
        roman_numbers_starting_49.put(40,"XL");
        roman_numbers_starting_49.put(9,"IX");
        roman_numbers_starting_49.put(4,"IV");

        String final_result = "";

        if(doesStartWith49(num)){

            for(int seted_num : roman_numbers_49_keys){
                if (seted_num <= num) {
                    num-=seted_num;
                    final_result+=roman_numbers_starting_49.get(seted_num);
                    final_result += intToRoman(num);
                    break;
                }
            }

        }else {

            for(int seted_num : roman_keys){
                if (seted_num <= num) {
                    num-=seted_num;
                    final_result+=roman_numbers.get(seted_num);
                    final_result += intToRoman(num);
                    break;
                }
            }

        }

         return final_result;
    }
    public boolean doesStartWith49(int num){
        int count=0,num_copy = num;
        while (num>0){
            num /=10;
            count+=1;
        }

        if(Math.floor(num_copy/Math.pow(10,count-1))== 4.0 || Math.floor(num_copy/Math.pow(10,count-1)) == 9.0 ){
            return true;
        }else{
            return false;
        }
        
    }

}
