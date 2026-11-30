import java.util.Scanner;
// Count how many elements are common between two arrays.
public class p6 {
    
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the size of an array: ");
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
    int count = 0;
    System.out.println(" no. of common elements are:");
for(int i = 0; i<arr.length; i++){
    for(int j=0; j<arr2.length; j++){
        if(arr[i]==arr2[j]){
            found = true;
            count++;
            break;
        }
    }
}
 if (found == false){
            System.out.println("no common elements are found");
        }

        else {
            System.out.print(count);
        }

}

}

