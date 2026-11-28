import java.util.Scanner;

public class p5 {
    public static void main(String[] args) {
        
     Scanner sc = new Scanner(System.in);
        System.out.print("enter no. of element:");
        int n = sc.nextInt();
        int arr[] = new int[n];
         for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
         } 
        int min = Integer.MAX_VALUE;
        for(int i = 0; i<n; i++){
            if(min>arr[i]){
                min = arr[i];
            }
        }
        System.out.print("minimum element:"+min);
   }
}
