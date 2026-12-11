#include <iostream>
using namespace std;

void bubble_sort(int array[] , int n){
    int copy_n = n;
    for(int j=0;j<n;j++){
        for(int i=0;i<copy_n-1;i++){
            if(array[i+1]>array[i]){
                int temp = array[i];
                array[i] =  array[i+1];
                array[i+1] = temp;
            }
        }
        copy_n--;
    }
}
int sum(int array[] , int n){
    int sum = 0;
    for(int i=0;i<n;i++){
        sum+=array[i];
    }
    return sum;
}
int main(){
    int n , coin_count = 0 , coin_sum = 0;
    cin>>n;

    int array[n];
    for(int i=0;i<n;i++){
        cin>>array[i];
    }
    bubble_sort(array,n);
    int total_sum = sum(array , n);

    for(int i = 0;i<n;i++){
        coin_count++;
        coin_sum += array[i];

        if(coin_sum >(total_sum-coin_sum)) break;
    }

    cout<<coin_count;
}

 
