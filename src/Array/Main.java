package Array;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Arrayss arr= new Arrayss();
        int []a={3,7,8,4,9};
        int result= arr.linearSearch(a,12);
        if(result!=-1)
        System.out.println("value found at index:"+result);
        else
        System.out.println(" found not found");

        // arr.delete(a,2);
       /// arr.traversal(a);

        //int []a2= new int[4];
        //arr.input(a2);
      //  arr.reverse_traversal(a2);
       // arr.traversal2(a);




        // System.out.println(Arrays.toString(a2));




    }
}
