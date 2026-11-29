// Swap alternate elements (1st ↔ 2nd, 3rd ↔ 4th, etc.).
import java.util.Scanner;
public class p9 {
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
    int temp;
    int i = 0;
    while(i<arr.length-1){
        temp=arr[i];
        arr[i]=arr[i+1];
        arr[i+1]=temp;
        i=i+2;
    }
     System.out.println("swaped elements are:");
    for(int j= 0; j<arr.length; j++){
        System.out.print(arr[j]+" ");

    }
}
}
