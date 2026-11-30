import java.util.Scanner;
public class p1 {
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

    int arr2[] = new int[n];
    System.out.print("enter elements of second array: ");
    for(int i= 0; i<arr2.length; i++){
    arr2[i] = sc.nextInt();
    }
    System.out.print("your entered elements are ");
    for(int i= 0; i<arr2.length; i++){
        System.out.print(arr2[i]+" ");
    }
    boolean unique = true;
    for(int i =0; i<arr2.length; i++){
        if(arr[i]!=arr2[i]){
            unique = false;
           
        }
    }
    if(unique==false){
        System.out.println("elmentsof two arrays are not equal");

    }
    else{
      System.out.println("elments are equal");
    }
    }

    
}
