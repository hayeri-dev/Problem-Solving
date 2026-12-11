#include <iostream>
using namespace std;

int main(){
    long long int n ,k;
    cin>>n>>k;

    if(k>(n+1)/2){//its even
        k = k - (n+1)/2;
        cout<<2*k;
    }else{// its odd
        cout<<(2*k-1);
    }
}
