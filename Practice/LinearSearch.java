package Practice;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr={12,3,27,53,18,62,88,6,53};
        int target=18;
        boolean found=false;
        for(int i=0;i<arr.length; i++){
            if(arr[i]==target){
               found=true;
                break;
                
            }
            
        }
        if(found==true){
            System.out.println("Target exist");
        }
        else{
            System.out.println("target not found");
        }
    }
    
}
