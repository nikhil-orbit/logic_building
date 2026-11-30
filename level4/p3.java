// Merge two arrays into a third array.
import java.util.Scanner;
public class p3 {
    public static void main(String[] args) {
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

    int arr2[] = new int[n];
    System.out.print("enter elements of second array: ");
    for(int i= 0; i<arr2.length; i++){
    arr2[i] = sc.nextInt();
    }
    System.out.print("your entered elements are ");
    for(int i= 0; i<arr2.length; i++){
        System.out.print(arr2[i]+" ");
    }
    int m = arr.length + arr2.length;
    int arr3[] = new int[m];
    for(int i=0; i<arr.length; i++){
        arr3[i]=arr[i];
        arr3[i+n]=arr2[i];
    }
    System.out.print("merged array");
    for(int i= 0; i<arr3.length; i++){
        System.out.print(arr3[i]+" ");
    }
        
    } 
}
    

