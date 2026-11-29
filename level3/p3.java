import java.util.Scanner;
public class p3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the no. of elements:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int replace[] = new int[n];
        for(int i = 0; i<arr.length; i++){
            if(arr[i]<0){
                arr[i] = 0;
            }
        }
        System.out.print("replaced array");
        for(int i = 0; i<arr.length; i++){
          replace[i] = arr[i];
            System.out.print(replace[i]+ " ");
        }
    }
    
}
