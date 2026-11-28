public class p8 {
    public static void main(String[] args){
        int arr[] = {34,89,24,65,17,32,23};
        
        int count1 = 0;
        for(int i=0; i<arr.length; i++){
          int count = 0;
            for(int j=1; j<=arr[i]; j++){
                if(arr[i]%j==0){
                    count++;
                }
            }
          if(count == 2)
            {
             count1++;
            }
        }
         
        System.out.print("counting of prime no. is: "+count1);
    }
    
}
