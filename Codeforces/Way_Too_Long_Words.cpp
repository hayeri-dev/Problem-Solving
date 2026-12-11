#include <iostream>
using namespace std;

int main(){
    int n;
    cin>>n;

    string inp;
    int string_len;
    for(int i=0;i<n;i++){
        cin>>inp;
        string_len = inp.length();
        if(string_len>10){
            cout<<inp[0]<<string_len-2<<inp[string_len-1]<<endl;
        }else{
            cout<<inp<<endl;
        }
    }
}


