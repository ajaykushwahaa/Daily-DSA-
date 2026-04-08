package Practice;

import java.util.Scanner;

public class Practice2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter Student name");
        String s=sc.nextLine();
        System.out.println("enter 5 subjects marks");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        int e=sc.nextInt();
        totalMarks(a,b,c,d,e);
    }
    public static int totalMarks(int a,int b,int c,int d,int e){
        int sum=(a+b+c+d+e);
        System.out.println(sum);
        return sum;
    }
    //return sum;
    
}
