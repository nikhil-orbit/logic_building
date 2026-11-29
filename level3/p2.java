// create a new array containing only even elements.
import java.util.Scanner;
public class p2 { 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the no.of elements:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements: ");
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("your entered elements are:");
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+ " ");

        }
        int count = 0;
        int even[] = new int[arr.length];
        for(int i =0; i<arr.length; i++){
            if(arr[i]%2==0){
                even[count]=arr[i];
                count++;
            }
        
        }
         
         System.out.print("eeven elements are:");
         for( int i = 0; i<count; i++){
            System.out.print(even[i]+ " ");

    }
}
}
