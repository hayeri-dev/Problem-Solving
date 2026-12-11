#include <iostream>
using namespace std;

int main(){
    int n;
    cin>>n;

    int total_solved =0;

    for(int i=0;i<n;i++){
        int temp =0;

        for(int i=0;i<3;i++){
            int m;
            cin>>m;
            temp+=m;
        }

        if(temp >1) total_solved++;
    }

    cout<<total_solved;
}


