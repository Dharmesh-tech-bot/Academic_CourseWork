package SEARCHING.JAVA;

import java.util.Scanner;

public class Searching{
     int size;
     int arr[]=null;
     int target;
    Scanner sc=new Scanner(System.in);

    public void setInput(){
        System.out.println("\nEnter size of array:" );
        size=sc.nextInt();

        arr=new int[size];

        for(int i=0; i<size; i++){
            System.out.println("Enter "+(i+1)+" element: ");
            int ele=sc.nextInt();
            arr[i]=ele;
        }

        System.out.println("\nEnter searching value: ");
        target=sc.nextInt();
    }

    public void getAlgo(){
        System.out.println("1.linear_search--> for unsorted array");
        System.out.println("2.binary_search--> for sorted array");
    }

    public int linear_search(){
        for(int i=0; i<size; i++){
            if(target==arr[i]){
                return i;
            }
        }
        return -1;
    }

    public int binary_search(){

        int left=0;
        int right=size-1;

        while(left<=right){
            int mid=left+(right-left)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]>target){
                right=mid-1;
            }else{
                left=mid+1;
            }
        }

        return -1;
    }

    public void display(int res){
        if(res != -1)
            System.out.println("Target "+target +" present at index "+res);
        else
            System.out.println(target +" is not found in the array.");
    }

}
