package SORTING.JAVA;

import java.util.Scanner;

public class Sorting{
    private int arr[]=null;
    private int size;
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
    }

    public void getAlgo(){
        System.out.println("1.Selection_Sort");
        System.out.println("2.Bubble_Sort");
        System.out.println("3.Insertion_Sort");
        System.out.println("4.Merge_Sort");
        System.out.println("5.Quick_Sort");
    }

    public void selection_sort(){
        for(int i=0; i<size;i++){
            int min=i;
            for(int j=i+1; j<size; j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }

            if(min != i){
                int temp=arr[i];
                arr[i]=arr[min];
                arr[min]=temp;
            }
        }
        
        for(int num:arr){
            System.out.print(num+"\t");
        }
    }


}

// public class Sorting {
//     public static void main(String[] args) {
//         algorithm a=new algorithm();
//         a.setInput();;
//         a.selection_sort();
//     }
// }


