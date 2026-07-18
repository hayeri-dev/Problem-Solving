#include <iostream>
using namespace std;

class Solution {
public:

    long long int c(int a , int b){

        long long output=1;

        if (b>a){
            return 0;
        }

        if ((a-b)<b){
            b = a-b;
        }

        for(int i =1;i<=b;i+=1){
            output = output * (a-i+1)/i;
        }
        return output;

}
    int climbStairs(int n) {

        int possibles=0;
      

        for(int i=1;n>=0;i+=1){
            possibles+=c(n+i-1,n);
            n-=2;
        }

        return possibles;

    }
};
