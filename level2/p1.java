import java.util.Scanner;
public class p1 {
    public static void  main(String[] args) {
     int arr[] = {3,5,18,54,12,9};
     boolean found = false;
     Scanner m = new Scanner(System.in);
     System.out.print("enter a number:");
     int key = m.nextInt();
     for(int i = 0; i<arr.length; i++){
        if(arr[i]==key){
           System.out.println("element found");
           found = true;
           break;
        }
     } 
    if (found == false){
     System.out.print("element not found");
    }

    }
    
}
