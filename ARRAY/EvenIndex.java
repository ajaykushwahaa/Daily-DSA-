package ARRAY;
import java.util.*;

public class EvenIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("size of array");
        int n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter elements of array");
        for(int i=0; i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(i%2==1)
                arr[i]=arr[i]*2;
            else
                arr[i]=arr[i]+10;
            System.out.print(arr[i]+" ");
        }
    
       

    }
    
}
