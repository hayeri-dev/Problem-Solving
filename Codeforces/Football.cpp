#include <iostream>
using namespace std;

int main(){
    string situation;
    int cinrow = 1; //count int a row

    cin>>situation;

    for(int i=1;i<situation.length();i++){
        if(situation[i-1] == situation[i]){
            cinrow++;
        }else{
            if(cinrow<7) cinrow = 1;
        }
    }

    if(cinrow<7){
        cout<<"NO";  
    }else{
        cout<<"YES";
    }
}

 
