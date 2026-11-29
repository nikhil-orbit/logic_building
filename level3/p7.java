// Rotate an array by three position to the left.
import java.util.Scanner;
public class p7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size of an array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0 ; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("yoour entered elements are:");
        for(int i =0 ; i<arr.length; i++){
            System.out.print(arr[i] +" ");
        }
        int temp[] = new int[3];
        for(int i = 0; i<3; i++){
            temp[i]=arr[i];
        }
        for(int i = 0; i<n-3; i++){
            arr[i]=arr[i+3];
        }
        for(int i = 0; i<3; i++){
            arr[n-3+i]=temp[i];
        }
        System.out.println("rotated array is:");
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }  
}
