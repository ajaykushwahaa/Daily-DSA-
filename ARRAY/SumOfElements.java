package ARRAY;

public class SumOfElements {
    public static void main(String[] args) {
        int[] arr={-6,3,5,-3,4,7};
        int sum=0;
        int product =1;
        for(int i=0;i<arr.length; i++){
            sum +=arr[i];
            product *=arr[i];
            
        }
       System.out.println(sum);
       System.out.println(product);
    }
    
}
