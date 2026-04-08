package Practice;
import java.util.Scanner;;

public class Practice7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.println("enter input");
        int[] ajay=new int[7];
       // System.out.println("enter input");
        for(int i=0;i<ajay.length;i++){
            ajay[i]=sc.nextInt();
           
        }
        for(int i=0;i<ajay.length;i++){
            System.out.println(ajay[i]+" ");
        }

        
    }

}
