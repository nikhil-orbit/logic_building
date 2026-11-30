import java.util.Scanner;
//Find element-wise product of two arrays
public class p8 {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("enter the size of array ");
    int n = sc.nextInt();
    int arr[] = new int[n];
    System.out.println("enter elements of array: ");
    for(int i = 0; i<arr.length; i++){
        arr[i] = sc.nextInt();

    }
    int arr2[] = new int[n];
    System.out.println("enter elements of array: ");
    for(int i = 0; i<arr2.length; i++){
        arr2[i] = sc.nextInt();
    }
    int arr3[] = new int[n];
    for(int i = 0; i<arr2.length; i++){
        arr3[i] = arr[i]*arr2[i];
    }
    
    System.out.println("product of corresponding elements of array: ");
    for(int i = 0; i<arr2.length; i++){
        System.out.print(arr3[i]+" ");
        
    }

  }
}

