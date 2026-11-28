public class p9 {
    public static void main(String[] args){
        int arr[] = {20,25,89,67,34,75,78,01,45};
        int count = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]%3 == 0 && arr[i]%5==0){
               count++;
            }
        }
        System.out.print("no. of elements:"+count);
    } 
}
