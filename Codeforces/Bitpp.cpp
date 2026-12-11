#include <iostream>
using namespace std;

int main(){
    int n ,x = 0;
    string ope;

    cin>>n;

    for(int i=0;i<n;i++){
        cin>>ope;
        if(ope == "X++" || ope == "++X") x++;
        if(ope == "X--" || ope == "--X") x--;
    }

    cout<<x;
}

 
