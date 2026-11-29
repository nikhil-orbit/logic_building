import java.util.Scanner;
class p1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the no. of elements:");
        int n = sc.nextInt();
        System.out.print("enter the elements of array:");
        int arr[] = new int[n]; 
         for(int i = 0; i<arr.length; i++){
             arr[i] = sc.nextInt();
         }
        System.out.print("your entered elements are: ");
        for(int i =0; i<arr.length; i++){
        System.out.print(arr[i]+"  ");
    }
    int square[] = new int[n];
    for(int i = 0; i<square.length; i++ ){
        square[i] = arr[i]*arr[i];
    }
    System.out.println("square elements:");
    for(int i = 0; i<arr.length; i++){
        System.out.print(square[i]+ " ");
    }

    }
}