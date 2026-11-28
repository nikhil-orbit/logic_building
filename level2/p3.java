import java.util.Scanner;
public class p3 {
    public static void main(String[] agrs){
        int arr[] = {52,41,32,96,41};
        Scanner sc = new Scanner(System.in);
        System.out.print("enter an element:");
        int m = sc.nextInt();
        int index = -1;
        for (int i = 0;i <arr.length; i++){
            if(arr[i]== m){
                index = i;
               
            }
        }
        System.out.print("first occurence of element is at index "+index);

    }

    
}
