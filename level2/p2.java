import java.util.Scanner;
public class p2 {
    public static void main(String[] args){
        int arr[] = {52,85,61,41,78,52,61,52};
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number");
        int key = sc.nextInt();
        int count = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]==key){
                count++;
            }
        }
        System.out.print("the element "+key+" appears "+count+" times ");



    }
    
}
