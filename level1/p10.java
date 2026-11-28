import java.util.Scanner;
public class p10 {
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the no. of elements:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("please enter elements");
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int k = 8;
        System.out.println("elements greater than 8 are:");
        for(int i = 0; i<n; i++){
            if(arr[i]>k){
                System.out.println( +arr[i]);
            }
        }
        
    } 
}
    

