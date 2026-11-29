// Reverse an array (without using built-in reverse)
import java.util.Scanner;
class p6{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the sizee of an array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int start = 0;
        int end = n-1;
        int temp;
        while(start<end){
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println("reversed array is: ");
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] +" ");
        }

         

    }


}