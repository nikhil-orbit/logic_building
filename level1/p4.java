import java.util.Scanner;
public class p4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter no. of element:");
        int n = sc.nextInt();
        int arr[] = new int[n];
         for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
         } 
        int max = Integer.MIN_VALUE;
        for(int i = 0; i<n; i++){
            if(arr[i]>max){
                max = arr[i];

            }
        }
        System.out.print("maximum element:"+max);
        
    
}
}
