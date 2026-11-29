// Swap the first and last elements of the array
import java.util.Scanner;
public class p5 {
    public static void main(String[] args){
    Scanner sc =  new Scanner(System.in);
        System.out.print("enter the no. of element ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("enter the elements: ");
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int m = n-1;
        int temp;
        for(int i = 0; i<arr.length; i++){
            if(i==m){
                temp = arr[i];
                arr[i] = arr[0];
                arr[0]= temp;
            }
        }
        System.out.print("your replaced are: ");
         for(int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i]+ " ");

        }

    
    }
}

