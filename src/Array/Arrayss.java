package Array;

import java.util.Scanner;

public class Arrayss {

    Scanner scanner =new Scanner(System.in);

    public void traversal(int []a){
        for(int i=0; i<a.length;i++)
            System.out.println("Index["+i+"]="+a[i]);
    }
    public void reverse_traversal(int []a){
        for(int i=a.length-1; i>=0;i--)
            System.out.println("Index["+i+"]="+a[i]);
    }

public void traversal2(int []a){
         for(int e:a)
            System.out.println(e);
}

public void input(int []a){
    System.out.println("Enter "+a.length+" elements");
    for(int i=0; i<a.length;i++){
        a[i]=scanner.nextInt();
    }
}
public void update(int []a,int index, int nvalue){
        if(index<0 ||index >=a.length)
            System.out.println("Index not found");
        else{
        a[index]=nvalue;}

}


public void delete(int []a,int index){
    if(index<0 ||index >=a.length)
        System.out.println("Index not found");
        else{
            a[index]=0;}

    }
    //a{1,15,17,19,19}      1
    public void shift_left_delete(int []a,int index){
        if(index<0 ||index >=a.length){
            System.out.println("Index not found");}
        else{
        for(int i=index; i<a.length-1;i++ ){  //4
            a[i]=a[i+1];
        }
        a[a.length-1]=Integer.MIN_VALUE;}

}


public int linearSearch(int []a, int svalue){
        for(int i=0; i<a.length;i++){
            if(svalue==a[i])
                return i;
        }
        return -1;
}
//a{1,3,5,12,15,17,19}     s=15 , f=4, l=4
public int binarySearch(int []a, int svalue , int findex, int lindex){
      while (findex<=lindex) {
          int mid = (findex + lindex) / 2;  //4
          if (svalue == a[mid])
              return mid;
          if (svalue > a[mid])
              findex = mid + 1;
          if (svalue < a[mid])
              lindex = mid - 1;  //4
      }
      return -1;
    }
    public int binarySearch(int []a, int svalue){
        int findex=0, lindex=a.length-1;
        while (findex<=lindex) {
            int mid = (findex + lindex) / 2;  //4
            if (svalue == a[mid])
                return mid;
            if (svalue > a[mid])
                findex = mid + 1;
            if (svalue < a[mid])
                lindex = mid - 1;  //4
        }
        return -1;
    }


}







