//Replace all even numbers with 1 and all odd with 0.
import java.util.Scanner;
public class p4 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("enter the no. of element ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("enter the elements: ");
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("you entered elments are: ");
        for(int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i]+ " ");

        }
        int rep[] = new int[n];
        for(int i = 0; i<rep.length; i++){
            if(arr[i]%2==0){
                arr[i] = 1;
            }
            else{
                arr[i] = 0;
            }
        }
         System.out.print("your replaced are: ");
         for(int i = 0; i<arr.length; i++)
        {
            rep[i]=arr[i];
            System.out.print(rep[i]+ " ");

        }

        
    }
}
    

