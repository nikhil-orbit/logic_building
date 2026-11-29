// Copy one array to another manually.
import java.util.Scanner;
public class p10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    System.out.print("enter the size of an array: ");
    int n = sc.nextInt();
    int arr[] = new int[n];
    System.out.print("enter elements: ");
    for(int i= 0; i<arr.length; i++){
    arr[i] = sc.nextInt();
    }
    System.out.print("your entered elements are ");
    for(int i= 0; i<arr.length; i++){
        System.out.print(arr[i]+" ");
    }
    int copy[] = new int[n];
    for(int i= 0; i<arr.length; i++){
     copy[i] = arr[i];
    }
    System.out.print("your copied elements are ");
    for(int i= 0; i<arr.length; i++){
        System.out.print(copy[i]+" ");


    
   }
  }
} 
