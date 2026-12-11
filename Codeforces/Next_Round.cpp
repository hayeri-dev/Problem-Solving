#include <iostream>
using namespace std;

int main(){
    int n ,k,score,total,k_th;
    bool flag = false;
    cin>>n>>k;
    total=k;

    for(int i=0;i<n;i++){
        cin>>score;

        if(flag){
            if(score == k_th && score>0) total++;
        }else{
            if(score<=0) total--;
        }

        if(i+1 == k){
            k_th = score;
            flag = true;
        }

    }

    cout<<total;
}

 
