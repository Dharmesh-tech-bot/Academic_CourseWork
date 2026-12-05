#include <iostream>
using namespace std;

int binary_search(int arr[], int size, int target){
    int start=0;
    int last=size-1;

    while(start<last){
        int mid=start + (last-start)/2;
        if(arr[mid]==target){
            return mid;
        }else if(arr[mid]<=target){
            start=mid+1;
        }else{
            last=mid-1;
        }
    }
    return -1;
}

int main()
{
    int size;
    cout<<"/nEnter Size of the array: ";
    cin>>size;

    int arr[size];
    cout<<"\nEnter element is sorted format: "<<endln;
    for(int i=0; i<size; i++){
        cout<<"Enter "<<i+1<<" element: ";
        cin>>arr[i];
    }
    
    int target;
    cout<<"\nEnter searching value: ";
    cin>>target;

    int ans = binary_search(arr,size,target);

    if(ans == -1){
        cout<<target<<" is not available in the arr.";
    }else{
        cout<<target<<" is available at "<<i<< "index and "<<i+1<<"position in the arr.";
    }

    return 0;
}