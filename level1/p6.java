import java.util.Scanner;
public class p6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter no. of elements:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("enter elements in array");
        for(int i=0; i<n; i++){
          arr[i]=sc.nextInt();
        }
        int count1 = 0;
        int count2 = 0;
        int count3 = 0;

        for(int i = 0; i<n; i++){
            if(arr[i]<0){
                count1++;
        
            }
            else if (arr[i]>0){
                count2++;
            }
            else{
                count3++;
            }
        }
        System.out.println("no. of negative:"+count1);
        System.out.println("no. of positive:"+count2);
        System.out.println("no. of zero:"+count3);
    }
    
}
