package Practice;

import java.util.Scanner;

public class Practice1 {
    public static void main(String[] args) {
        //System.out.println(Math.sqrt(64));
        //System.out.println(Math.max(3,364));
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number");
        int a= sc.nextInt();
        
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        int max1=Math.max(a,b);
        int max2=Math.max(c,d);

        System.out.println("Max number is "+ Math.max(max1,max2));
    }
    
}
