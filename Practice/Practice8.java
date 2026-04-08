package Practice;
import java.util.Scanner;

public class Practice8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array");
        int n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter elements of array");

        //input
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            
        }
        //print negaticve 
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            
          // if(arr[i]<0){
                //System.out.println(arr[i]+" is Negative number");
               // System.out.print(arr[i]+" ");
          //  } 
        }
        System.out.println(sum);


    }
    
}
