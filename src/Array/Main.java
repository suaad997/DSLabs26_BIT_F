package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Arrayss arr= new Arrayss();
        int []a={3,17,8,4,9,2,12,7,1};
        arr.shift_left_delete(a,1);
        arr.shift_left_delete(a,1);

        arr.traversal(a);

//        Arrays.sort(a);
//        arr.traversal(a);
//
//        int result= arr.binarySearch(a,13,0,a.length-1);
//        if(result!=-1)
//        System.out.println("value found at index:"+result);
//        else
//        System.out.println(" found not found");

        // arr.delete(a,2);
       /// arr.traversal(a);

        //int []a2= new int[4];
        //arr.input(a2);
      //  arr.reverse_traversal(a2);
       // arr.traversal2(a);




        // System.out.println(Arrays.toString(a2));




    }
}
