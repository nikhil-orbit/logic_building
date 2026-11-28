import java.util.Scanner;
public class p2 {
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      System.out.print("enter the number of elements");
      int n = sc.nextInt();
      int arr[] = new int[n];
      System.out.print("enter elements:");
      for(int i=0; i<n; i++){
        arr[i] = sc.nextInt();
      }
      System.out.println("sum of elements you entered:");
      int sum = 0;
      for(int i = 0; i<n; i++){
        sum = sum+arr[i];
      }
      System.out.print(sum);

    }
    
}
