 import java.util.Scanner;
public class p1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of elements:");
        int n =   sc.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n;i++){
             arr[i] =  sc.nextInt();
        }
        System.out.println("your entered elements are:");
        for(int i = 0; i<n; i++){
            System.out.print(arr[i]+"  ");
        }
    }
}
