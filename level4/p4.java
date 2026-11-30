// Find the common elements between two arrays.
import java.util.Scanner;
public class p4 {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("enter the size of an array: ");
    int n = sc.nextInt();
    int arr[] = new int[n];
    System.out.println("enter elements: ");
    for(int i= 0; i<arr.length; i++){
    arr[i] = sc.nextInt();
    }
    System.out.println("your entered elements are ");
    for(int i= 0; i<arr.length; i++){
        System.out.print(arr[i]+" ");
    }

    int arr2[] = new int[n];
    System.out.println("enter elements of second array: ");
    for(int i= 0; i<arr2.length; i++){
    arr2[i] = sc.nextInt();
    }
    System.out.println("your entered elements are ");
    for(int i= 0; i<arr2.length; i++){
        System.out.print(arr2[i]+" ");
    }
    boolean found = false;
    System.out.println("common elements are:");
for(int i = 0; i<arr.length; i++){
    for(int j=0; j<arr2.length; j++){
        if(arr[i]==arr2[j]){
            System.out.print(" "+arr[i]);
            found = true;
            break;
        }
    }
}
 if (found == false){
            System.out.println("no common elements are found");
        }

}

}
