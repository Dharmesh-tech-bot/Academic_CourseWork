import java.util.Scanner;
import SORTING.JAVA.Sorting;

public class run {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
/* 
        Searching a = new Searching();
        a.getAlgo();
        a.setInput();

        int res1=a.linear_search();
        System.out.print("Answer from linear Search: ");
        a.display(res1);

        int res2=a.binary_search();
        System.out.print("Answer from Binary Search: ");
        a.display(res2);

*/
        Sorting b = new Sorting();
        b.getAlgo();
        b.setInput();
        b.selection_sort();
    }
}