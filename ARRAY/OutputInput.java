package ARRAY;

import java.util.Scanner;

public class OutputInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int[] arr={4,6,7,9-10};
        // for(int i=0; i<arr.length;i++){
        //     System.out.print(arr[i]+" ");

        int[] karan=new int[5];
        for(int i=0; i<karan.length; i++){
            karan[i]=sc.nextInt();


        }
        for(int i=0; i<5;i++){
            System.out.print(karan[i]+ " ");
        }
        

        
    }
    
}
