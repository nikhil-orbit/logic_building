public class p5 {
    public static void main(String[] args) {
        int arr[] =  {74,65,74,52,85,41,25,41};
        boolean unique = true;
        // check or unique element
        for(int i = 0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]==arr[j]){
                    unique = false;
                }
            }
        }
        if( unique==true ){
            System.out.print("elments are unique");
        }
        else
        {
            System.out.print("elments are not unique");
        }
    }
    
}
